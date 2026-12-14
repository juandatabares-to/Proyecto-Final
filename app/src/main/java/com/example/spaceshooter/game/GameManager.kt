package com.example.spaceshooter.game

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.spaceshooter.controller.BossController
import com.example.spaceshooter.controller.BulletController
import com.example.spaceshooter.controller.CollisionController
import com.example.spaceshooter.controller.EffectsController
import com.example.spaceshooter.controller.EnemyController
import com.example.spaceshooter.controller.EnemyFactory
import com.example.spaceshooter.controller.PlayerController
import com.example.spaceshooter.controller.PowerUpController
import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.GameEvent
import com.example.spaceshooter.model.GameRecord
import com.example.spaceshooter.model.GameState
import com.example.spaceshooter.model.GameStatus
import com.example.spaceshooter.model.LevelPhase
import com.example.spaceshooter.model.PowerUpType
import kotlin.random.Random

/**
 * Coordina la partida (HU-01 / T04). No contiene reglas de cada objeto: las
 * delega a los controladores, y solo decide el ORDEN de las acciones en cada
 * cuadro y las consecuencias (puntos, vidas, niveles, estados).
 *
 * No depende de Android: todo se puede probar con JUnit (ver app/src/test).
 */
class GameManager(
    val config: GameConfig = GameConfig(),
    random: Random = Random.Default,
) {
    private val playerController = PlayerController(config)
    private val enemyFactory = EnemyFactory(random)
    private val enemyController = EnemyController()
    private val bulletController = BulletController(config)
    private val collisionController = CollisionController()
    private val bossController = BossController(config)
    private val powerUpController = PowerUpController(config, random)
    private val effectsController = EffectsController(config, random)

    /** Estado observable: al asignarle una copia nueva, Compose redibuja. */
    var state by mutableStateOf(
        GameState(lives = config.initialLives, bulletSpeedRatio = config.defaultBulletSpeedRatio)
    )
        private set

    private var lastShotAt = Float.NEGATIVE_INFINITY
    private var spawnTimer = 0f
    private var nextId = 0L
    private val pendingEvents = mutableListOf<GameEvent>()

    private fun newId(): Long = nextId++
    private fun emit(event: GameEvent) { pendingEvents += event }

    /** Entrega (y borra) los eventos ocurridos desde la última llamada. Los usa la UI para sonidos. */
    fun consumeEvents(): List<GameEvent> {
        val events = pendingEvents.toList()
        pendingEvents.clear()
        return events
    }

    val currentLevel: LevelConfig get() = Levels.get(state.level)

    // ---------------------------------------------------------------- Pantalla y entrada

    /** Se llama cuando Compose mide el área de juego. */
    fun onAreaSizeChanged(width: Float, height: Float) {
        if (width <= 0f || height <= 0f) return
        if (width == state.areaWidth && height == state.areaHeight) return
        state = state.copy(
            areaWidth = width,
            areaHeight = height,
            player = playerController.create(width, height),
            stars = effectsController.createStars(width, height),
        )
    }

    fun onDrag(dx: Float, dy: Float) {
        if (!isPlaying()) return
        state = state.copy(
            player = playerController.move(state.player, dx, dy, state.areaWidth, state.areaHeight)
        )
    }

    // ---------------------------------------------------------------- Estados (HU-04)

    /** Inicia o reinicia una partida (HU-04 / T07). El récord se conserva. */
    fun startGame() {
        lastShotAt = Float.NEGATIVE_INFINITY
        spawnTimer = 0f
        pendingEvents.clear()
        state = state.copy(
            status = GameStatus.PLAYING,
            player = if (state.isReady) playerController.create(state.areaWidth, state.areaHeight) else state.player,
            enemies = emptyList(),
            bullets = emptyList(),
            enemyBullets = emptyList(),
            powerUps = emptyList(),
            explosions = emptyList(),
            boss = null,
            score = state.score.reset(),
            lives = config.initialLives,
            invulnerableTime = 0f,
            level = 1,
            levelPhase = LevelPhase.WAVES,
            killsThisLevel = 0,
            enemiesDestroyed = 0,
            activePowerUps = emptyMap(),
            elapsedTime = 0f,
            bannerTime = config.levelBannerDuration,
            shotsFired = 0,
        )
    }

    fun pause() {
        if (state.status == GameStatus.PLAYING) state = state.copy(status = GameStatus.PAUSED)
    }

    fun resume() {
        if (state.status == GameStatus.PAUSED) state = state.copy(status = GameStatus.PLAYING)
    }

    fun goToMenu() {
        state = state.copy(status = GameStatus.MENU)
    }

    /** El récord guardado se carga al abrir la app (HU-05 / T06). */
    fun setBestScore(best: Int) {
        if (best > state.score.best) state = state.copy(score = state.score.copy(best = best))
    }

    /** Resumen de la partida para guardarlo (HU-05 / T05, HU-12 / T04). */
    fun buildRecord(nowMillis: Long): GameRecord = GameRecord(
        dateMillis = nowMillis,
        score = state.score.current,
        level = state.level,
        enemiesDestroyed = state.enemiesDestroyed,
        durationSeconds = state.elapsedTime.toInt(),
        victory = state.status == GameStatus.VICTORY,
    )

    // ---------------------------------------------------------------- Disparo (HU-02, HU-08)

    /** Botón y disparo automático pasan por aquí, así ambos respetan el límite de frecuencia. */
    fun shoot(): Boolean {
        if (!isPlaying()) return false
        val cooldown = if (state.hasPowerUp(PowerUpType.RAPID_FIRE)) config.rapidFireCooldown else config.fireCooldown
        if (!bulletController.canShoot(state.elapsedTime, lastShotAt, state.bullets.size, cooldown)) return false

        val newBullets = bulletController.create(
            player = state.player,
            areaWidth = state.areaWidth,
            areaHeight = state.areaHeight,
            speedRatio = state.bulletSpeedRatio,
            triple = state.hasPowerUp(PowerUpType.TRIPLE_SHOT),
            nextId = ::newId,
        )
        lastShotAt = state.elapsedTime
        state = state.copy(bullets = state.bullets + newBullets, shotsFired = state.shotsFired + 1)
        emit(GameEvent.SHOT)
        return true
    }

    fun setAutoFire(enabled: Boolean) {
        state = state.copy(autoFire = enabled)
    }

    fun setBulletSpeedRatio(ratio: Float) {
        state = state.copy(
            bulletSpeedRatio = ratio.coerceIn(config.minBulletSpeedRatio, config.maxBulletSpeedRatio)
        )
    }

    // ---------------------------------------------------------------- Bucle principal

    /**
     * Avanza el juego un cuadro. Mover según el tiempo (dt) hace que la
     * velocidad sea igual en pantallas de 60 Hz y de 120 Hz.
     */
    fun update(deltaSeconds: Float) {
        if (!state.isReady) return
        val dt = deltaSeconds.coerceIn(0f, config.maxDeltaTime)

        // El fondo se anima siempre, también en el menú y en pausa no (se ve congelado).
        if (state.status != GameStatus.PAUSED) {
            state = state.copy(stars = effectsController.moveStars(state.stars, dt, state.areaWidth, state.areaHeight))
        }
        if (state.status != GameStatus.PLAYING) {
            // Las explosiones terminan de animarse aunque la partida haya terminado.
            if (state.status != GameStatus.PAUSED && state.explosions.isNotEmpty()) {
                state = state.copy(explosions = effectsController.updateExplosions(state.explosions, dt))
            }
            return
        }

        updateTimers(dt)
        updateEnemies(dt)
        updateProjectiles(dt)
        updateBoss(dt)
        resolveCollisions()
        updateLevelProgress()

        if (state.status == GameStatus.PLAYING && state.autoFire &&
            state.elapsedTime - lastShotAt >= config.autoFireInterval
        ) {
            shoot()
        }
    }

    private fun updateTimers(dt: Float) {
        state = state.copy(
            elapsedTime = state.elapsedTime + dt,
            invulnerableTime = (state.invulnerableTime - dt).coerceAtLeast(0f),
            bannerTime = (state.bannerTime - dt).coerceAtLeast(0f),
            activePowerUps = powerUpController.tick(state.activePowerUps, dt),
            explosions = effectsController.updateExplosions(state.explosions, dt),
        )
    }

    /** Mueve, retira y genera enemigos. Solo aparecen enemigos durante la fase de oleadas. */
    private fun updateEnemies(dt: Float) {
        var enemies = state.enemies
            .map { enemyController.move(it, dt, state.areaWidth, state.player.centerX) }
            .filterNot { enemyController.isOutOfArea(it, state.areaHeight) }

        if (state.levelPhase == LevelPhase.WAVES) {
            spawnTimer += dt
            val level = currentLevel
            if (spawnTimer >= level.spawnInterval) {
                spawnTimer -= level.spawnInterval
                enemies = enemies + enemyFactory.createForLevel(level, newId(), state.areaWidth, state.areaHeight)
            }
        }
        state = state.copy(enemies = enemies)
    }

    private fun updateProjectiles(dt: Float) {
        state = state.copy(
            bullets = state.bullets
                .map { bulletController.move(it, dt) }
                .filter { it.active && !bulletController.isOutOfArea(it, state.areaWidth) },
            enemyBullets = state.enemyBullets
                .map { bossController.moveBullet(it, dt) }
                .filterNot { bossController.isBulletOutOfArea(it, state.areaWidth, state.areaHeight) },
            powerUps = state.powerUps
                .map { powerUpController.move(it, dt) }
                .filterNot { powerUpController.isOutOfArea(it, state.areaHeight) },
        )
    }

    private fun updateBoss(dt: Float) {
        val boss = state.boss ?: return
        val moved = bossController.move(boss, dt, state.areaWidth, state.areaHeight)
        val (attacked, newBullets) = bossController.attack(moved, state.player, state.areaWidth, state.areaHeight, ::newId)
        state = state.copy(boss = attacked, enemyBullets = state.enemyBullets + newBullets)
    }

    // ---------------------------------------------------------------- Colisiones (HU-03)

    private fun resolveCollisions() {
        // 1. Proyectiles contra enemigos.
        val result = collisionController.resolveBulletsVsEnemies(state.bullets, state.enemies)
        state = state.copy(bullets = result.bullets, enemies = result.enemies)
        if (result.hits > 0) emit(GameEvent.ENEMY_HIT)
        result.destroyed.forEach { onEnemyDestroyed(it) }

        // 2. Proyectiles contra el jefe.
        state.boss?.let { boss ->
            val bossResult = collisionController.resolveBulletsVsBoss(state.bullets, boss, config.weakPointMultiplier)
            state = state.copy(bullets = bossResult.bullets, boss = bossResult.boss)
            if (bossResult.hits > 0) emit(GameEvent.BOSS_HIT)
            if (bossResult.boss.isDefeated) onBossDefeated()
        }

        // 3. Power-ups recogidos (se usa el área completa de la nave para que sea fácil tomarlos).
        val collected = collisionController.powerUpsCollected(state.powerUps, state.player.bounds)
        if (collected.isNotEmpty()) {
            state = state.copy(powerUps = state.powerUps - collected.toSet())
            collected.forEach { applyPowerUp(it.type) }
        }

        // 4. Daño a la nave: enemigos, balas del jefe o el propio jefe.
        val hitbox = playerController.hitbox(state.player)
        collisionController.enemyHittingPlayer(state.enemies, hitbox)?.let { enemy ->
            // El enemigo que choca se destruye, sin dar puntos, para que no vuelva a golpear.
            state = state.copy(enemies = state.enemies - enemy)
            addExplosion(enemy.centerX, enemy.centerY, enemy.width)
            damagePlayer()
        }
        val bulletHits = collisionController.enemyBulletsHittingPlayer(state.enemyBullets, hitbox)
        if (bulletHits.isNotEmpty()) {
            state = state.copy(enemyBullets = state.enemyBullets - bulletHits.toSet())
            damagePlayer()
        }
        state.boss?.let { if (collisionController.bossTouchesPlayer(it, hitbox)) damagePlayer() }

        // Los proyectiles que impactaron se retiran en este mismo cuadro (HU-03 / T06).
        state = state.copy(bullets = state.bullets.filter { it.active })
    }

    private fun onEnemyDestroyed(enemy: Enemy) {
        addExplosion(enemy.centerX, enemy.centerY, enemy.width)
        val drop = powerUpController.maybeDrop(enemy.centerX, enemy.centerY, newId(), state.areaWidth, state.areaHeight)
        state = state.copy(
            score = state.score.add(enemy.points),             // HU-05 / T03
            killsThisLevel = state.killsThisLevel + 1,
            enemiesDestroyed = state.enemiesDestroyed + 1,
            powerUps = if (drop != null) state.powerUps + drop else state.powerUps,
        )
        emit(GameEvent.ENEMY_DESTROYED)
    }

    private fun addExplosion(centerX: Float, centerY: Float, size: Float) {
        state = state.copy(explosions = state.explosions + effectsController.createExplosion(newId(), centerX, centerY, size))
    }

    /**
     * HU-04 / T03 y T04: resta una vida y activa la invulnerabilidad.
     * Durante la invulnerabilidad se ignora cualquier impacto, así una misma
     * colisión (que dura varios cuadros) no quita varias vidas.
     */
    private fun damagePlayer() {
        if (state.isInvulnerable || state.status != GameStatus.PLAYING) return

        if (state.hasPowerUp(PowerUpType.SHIELD)) {
            state = state.copy(
                activePowerUps = state.activePowerUps - PowerUpType.SHIELD,
                invulnerableTime = config.shieldBlockInvulnerability,
            )
            emit(GameEvent.SHIELD_BLOCKED)
            return
        }

        val lives = state.lives - 1
        state = state.copy(lives = lives, invulnerableTime = config.invulnerabilityDuration)
        emit(GameEvent.PLAYER_HIT)
        if (lives <= 0) {
            // HU-04 / T05: derrota.
            addExplosion(state.player.centerX, state.player.centerY, state.player.width * 1.5f)
            state = state.copy(status = GameStatus.GAME_OVER, lives = 0)
            emit(GameEvent.GAME_OVER)
        }
    }

    /** HU-08: efecto de cada mejora. */
    private fun applyPowerUp(type: PowerUpType) {
        state = when (type) {
            PowerUpType.EXTRA_LIFE -> state.copy(lives = (state.lives + 1).coerceAtMost(config.maxLives))
            else -> state.copy(activePowerUps = state.activePowerUps + (type to type.duration))
        }
        emit(GameEvent.POWER_UP)
    }

    // ---------------------------------------------------------------- Niveles y jefe (HU-07, HU-09)

    private fun updateLevelProgress() {
        if (state.status != GameStatus.PLAYING) return
        when (state.levelPhase) {
            LevelPhase.WAVES -> if (state.killsThisLevel >= currentLevel.killsForBoss) {
                // HU-09 / T09: aviso antes de que aparezca el jefe.
                state = state.copy(levelPhase = LevelPhase.BOSS_WARNING, bannerTime = config.bossWarningDuration)
                emit(GameEvent.BOSS_WARNING)
            }
            LevelPhase.BOSS_WARNING -> if (state.bannerTime <= 0f) {
                state = state.copy(
                    levelPhase = LevelPhase.BOSS,
                    boss = bossController.create(currentLevel, state.areaWidth, state.areaHeight),
                )
            }
            LevelPhase.BOSS -> Unit
        }
    }

    /** HU-09 / T07, T08: derrota del jefe, recompensa y avance de nivel o victoria. */
    private fun onBossDefeated() {
        val boss = state.boss ?: return
        val level = currentLevel
        addExplosion(boss.centerX, boss.y + boss.height / 2f, boss.width)
        state = state.copy(
            boss = null,
            enemyBullets = emptyList(),
            score = state.score.add(level.bossReward),
            enemiesDestroyed = state.enemiesDestroyed + 1,
        )
        emit(GameEvent.BOSS_DEFEATED)

        if (Levels.isLast(state.level)) {
            state = state.copy(status = GameStatus.VICTORY)   // HU-04 / T09
            emit(GameEvent.VICTORY)
            return
        }

        // Recompensa: una vida extra cae donde estaba el jefe, y se pasa al siguiente nivel.
        val reward = powerUpController.create(
            PowerUpType.EXTRA_LIFE, boss.centerX, boss.y + boss.height, newId(), state.areaWidth, state.areaHeight,
        )
        spawnTimer = 0f
        state = state.copy(
            level = state.level + 1,
            levelPhase = LevelPhase.WAVES,
            killsThisLevel = 0,
            powerUps = state.powerUps + reward,
            bannerTime = config.levelBannerDuration,
        )
        emit(GameEvent.LEVEL_UP)
    }

    private fun isPlaying(): Boolean = state.isReady && state.status == GameStatus.PLAYING

    /** Solo para pruebas unitarias: permite preparar escenarios concretos. */
    internal fun setStateForTest(transform: (GameState) -> GameState) {
        state = transform(state)
    }
}
