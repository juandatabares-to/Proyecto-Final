package com.example.spaceshooter.game

import com.example.spaceshooter.model.Bullet
import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.EnemyType
import com.example.spaceshooter.model.GameEvent
import com.example.spaceshooter.model.GameStatus
import com.example.spaceshooter.model.LevelPhase
import com.example.spaceshooter.model.PowerUp
import com.example.spaceshooter.model.PowerUpType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlin.random.Random

/** Colisiones, vidas, estados, puntuación, niveles, power-ups y jefe (HU-03 a HU-09). */
class GameFlowTest {

    private lateinit var manager: GameManager
    private val state get() = manager.state

    @Before
    fun setUp() {
        // Sin probabilidad de power-up para que las pruebas sean predecibles.
        manager = GameManager(GameConfig(powerUpDropChance = 0f), Random(1))
        manager.onAreaSizeChanged(1080f, 1920f)
        manager.startGame()
        manager.consumeEvents()
    }

    /** Un enemigo justo encima de la nave. */
    private fun enemyOnPlayer(id: Long = 999, type: EnemyType = EnemyType.BASIC): Enemy {
        val p = state.player
        return Enemy(id, type, p.x, p.y, p.width, p.height, vx = 0f, vy = 0f)
    }

    /** Un enemigo quieto en el centro de la pantalla y un proyectil dentro de él. */
    private fun enemyWithBullet(type: EnemyType = EnemyType.BASIC): Pair<Enemy, Bullet> {
        val e = Enemy(500, type, 400f, 600f, 100f, 100f, vx = 0f, vy = 0f)
        val b = Bullet(501, 440f, 640f, 10f, 20f, speed = 0f)
        return e to b
    }

    private fun hitPlayer() {
        manager.setStateForTest { it.copy(enemies = listOf(enemyOnPlayer())) }
        manager.update(0.016f)
    }

    // ---------------------------------------------------------------- HU-03 Colisiones

    @Test
    fun `un proyectil que impacta destruye al enemigo, crea explosion y da puntos`() {
        val (e, b) = enemyWithBullet()
        manager.setStateForTest { it.copy(enemies = listOf(e), bullets = listOf(b)) }
        manager.update(0.016f)
        assertTrue(state.enemies.none { it.id == e.id })
        assertTrue(state.bullets.isEmpty())
        assertEquals(EnemyType.BASIC.points, state.score.current)
        assertEquals(1, state.explosions.size)
        assertTrue(GameEvent.ENEMY_DESTROYED in manager.consumeEvents())
    }

    @Test
    fun `el enemigo resistente sobrevive al primer impacto`() {
        val (e, b) = enemyWithBullet(EnemyType.TANK)
        manager.setStateForTest { it.copy(enemies = listOf(e), bullets = listOf(b)) }
        manager.update(0.016f)
        assertEquals(2, state.enemies.first { it.id == e.id }.health)
        assertEquals(0, state.score.current)
    }

    // ---------------------------------------------------------------- HU-04 Vidas y estados

    @Test
    fun `el jugador empieza con las vidas definidas`() {
        assertEquals(manager.config.initialLives, state.lives)
        assertEquals(GameStatus.PLAYING, state.status)
    }

    @Test
    fun `un choque quita una sola vida aunque dure varios cuadros`() {
        hitPlayer()
        assertEquals(2, state.lives)
        assertTrue(state.isInvulnerable)
        repeat(5) { hitPlayer() }   // sigue chocando durante la invulnerabilidad
        assertEquals(2, state.lives)
    }

    @Test
    fun `al terminar la invulnerabilidad otro choque si quita vida`() {
        hitPlayer()
        manager.setStateForTest { it.copy(invulnerableTime = 0f) }
        hitPlayer()
        assertEquals(1, state.lives)
    }

    @Test
    fun `con cero vidas termina la partida`() {
        repeat(3) {
            manager.setStateForTest { it.copy(invulnerableTime = 0f) }
            hitPlayer()
        }
        assertEquals(0, state.lives)
        assertEquals(GameStatus.GAME_OVER, state.status)
        assertTrue(GameEvent.GAME_OVER in manager.consumeEvents())
    }

    @Test
    fun `en pausa el juego no avanza y se puede reanudar`() {
        manager.update(0.05f)
        manager.pause()
        val time = state.elapsedTime
        repeat(20) { manager.update(0.05f) }
        assertEquals(time, state.elapsedTime, 0.0001f)
        assertFalse(manager.shoot())
        manager.resume()
        manager.update(0.05f)
        assertTrue(state.elapsedTime > time)
    }

    @Test
    fun `reiniciar restablece todo menos el record`() {
        val (e, b) = enemyWithBullet()
        manager.setStateForTest { it.copy(enemies = listOf(e), bullets = listOf(b)) }
        manager.update(0.016f)
        hitPlayer()
        manager.startGame()
        assertEquals(0, state.score.current)
        assertEquals(EnemyType.BASIC.points, state.score.best)
        assertEquals(3, state.lives)
        assertEquals(1, state.level)
        assertTrue(state.enemies.isEmpty() && state.bullets.isEmpty())
        assertEquals(GameStatus.PLAYING, state.status)
    }

    // ---------------------------------------------------------------- HU-05 Puntuación

    @Test
    fun `el record cargado se respeta y el resumen de partida es correcto`() {
        manager.setBestScore(5000)
        assertEquals(5000, state.score.best)
        manager.setBestScore(100)   // un valor menor no lo reemplaza
        assertEquals(5000, state.score.best)
        val record = manager.buildRecord(nowMillis = 123L)
        assertEquals(123L, record.dateMillis)
        assertEquals(1, record.level)
    }

    // ---------------------------------------------------------------- HU-08 Power-ups

    private fun collect(type: PowerUpType) {
        val p = state.player
        manager.setStateForTest { it.copy(powerUps = listOf(PowerUp(77, type, p.x, p.y, p.width, 0f))) }
        manager.update(0.016f)
    }

    @Test
    fun `el escudo absorbe un impacto sin quitar vida`() {
        collect(PowerUpType.SHIELD)
        assertTrue(state.hasPowerUp(PowerUpType.SHIELD))
        hitPlayer()
        assertEquals(3, state.lives)
        assertFalse(state.hasPowerUp(PowerUpType.SHIELD))
    }

    @Test
    fun `vida extra suma una vida sin pasar del maximo`() {
        collect(PowerUpType.EXTRA_LIFE)
        assertEquals(4, state.lives)
        repeat(5) { collect(PowerUpType.EXTRA_LIFE) }
        assertEquals(manager.config.maxLives, state.lives)
    }

    @Test
    fun `disparo triple y rapido`() {
        collect(PowerUpType.TRIPLE_SHOT)
        manager.shoot()
        assertEquals(3, state.bullets.size)
        collect(PowerUpType.RAPID_FIRE)
        repeat(3) { manager.update(0.05f) }  // 0.15 s: más que el cooldown rápido, menos que el normal
        assertTrue(manager.shoot())
    }

    @Test
    fun `los power-ups expiran`() {
        collect(PowerUpType.TRIPLE_SHOT)
        manager.setStateForTest { it.copy(invulnerableTime = 100f) }
        repeat(((PowerUpType.TRIPLE_SHOT.duration + 1f) / 0.05f).toInt()) { manager.update(0.05f) }
        assertFalse(state.hasPowerUp(PowerUpType.TRIPLE_SHOT))
    }

    // ---------------------------------------------------------------- HU-07 / HU-09 Niveles y jefe

    private fun reachBoss() {
        manager.setStateForTest { it.copy(killsThisLevel = manager.currentLevel.killsForBoss, invulnerableTime = 1000f) }
        manager.update(0.016f)
        assertEquals(LevelPhase.BOSS_WARNING, state.levelPhase)
        repeat(((manager.config.bossWarningDuration + 0.2f) / 0.05f).toInt()) { manager.update(0.05f) }
    }

    private fun defeatBoss() {
        manager.setStateForTest { it.copy(boss = it.boss!!.copy(health = 1, entering = false, y = it.boss!!.targetY)) }
        val boss = state.boss!!
        val b = Bullet(9999, boss.x + 5f, boss.y + 5f, 10f, 20f, speed = 0f)
        manager.setStateForTest { it.copy(bullets = listOf(b), invulnerableTime = 1000f) }
        manager.update(0.016f)
    }

    @Test
    fun `el jefe aparece tras destruir suficientes enemigos y deja de haber oleadas`() {
        reachBoss()
        assertEquals(LevelPhase.BOSS, state.levelPhase)
        assertNotNull(state.boss)
        val count = state.enemies.size
        repeat(40) { manager.update(0.05f) }
        assertTrue(state.enemies.size <= count)
    }

    @Test
    fun `derrotar al jefe da recompensa y pasa al siguiente nivel`() {
        reachBoss()
        val before = state.score.current
        defeatBoss()
        assertNull(state.boss)
        assertEquals(2, state.level)
        assertEquals(LevelPhase.WAVES, state.levelPhase)
        assertEquals(before + Levels.get(1).bossReward, state.score.current)
        assertTrue(state.powerUps.any { it.type == PowerUpType.EXTRA_LIFE })
        assertTrue(GameEvent.LEVEL_UP in manager.consumeEvents())
    }

    @Test
    fun `derrotar al jefe del ultimo nivel es victoria`() {
        manager.setStateForTest { it.copy(level = Levels.count) }
        reachBoss()
        defeatBoss()
        assertEquals(GameStatus.VICTORY, state.status)
        assertTrue(manager.buildRecord(0L).victory)
    }

    @Test
    fun `el jefe dispara al jugador`() {
        reachBoss()
        repeat(100) { manager.update(0.05f) }
        assertTrue(state.enemyBullets.isNotEmpty())
    }
}
