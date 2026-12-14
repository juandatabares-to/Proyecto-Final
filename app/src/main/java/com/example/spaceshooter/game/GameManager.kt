package com.example.spaceshooter.game

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.spaceshooter.controller.BulletController
import com.example.spaceshooter.controller.EnemyController
import com.example.spaceshooter.controller.PlayerController
import com.example.spaceshooter.model.GameState
import com.example.spaceshooter.model.GameStatus
import kotlin.random.Random

/**
 * Coordina la lógica de la partida (HU-01 / T04).
 *
 * GameScreen ya no calcula nada: solo le avisa a GameManager lo que pasa
 * (tamaño de pantalla, arrastre, botón de disparo, paso del tiempo) y dibuja
 * el GameState resultante. Cada tarea concreta se delega a un controlador.
 *
 * No depende de Android, así que se puede probar con pruebas unitarias normales.
 */
class GameManager(
    val config: GameConfig = GameConfig(),
    random: Random = Random.Default,
) {
    private val playerController = PlayerController(config)
    private val enemyController = EnemyController(config, random)
    private val bulletController = BulletController(config)

    /** Estado observable: al asignarle una copia nueva, Compose redibuja (T06). */
    var state by mutableStateOf(
        GameState(lives = config.initialLives, bulletSpeedRatio = config.defaultBulletSpeedRatio)
    )
        private set

    private var elapsed = 0f                          // segundos de partida
    private var lastShotAt = Float.NEGATIVE_INFINITY  // así el primer disparo siempre se permite
    private var spawnTimer = 0f
    private var nextId = 0L

    /** Se llama cuando Compose mide el área de juego. Coloca la nave abajo y al centro. */
    fun onAreaSizeChanged(width: Float, height: Float) {
        if (width <= 0f || height <= 0f) return
        if (width == state.areaWidth && height == state.areaHeight) return
        state = state.copy(
            areaWidth = width,
            areaHeight = height,
            player = playerController.create(width, height),
            enemies = emptyList(),
            bullets = emptyList(),
        )
    }

    /** Arrastre del dedo: mueve la nave dentro de los límites. */
    fun onDrag(dx: Float, dy: Float) {
        if (!canPlay()) return
        state = state.copy(
            player = playerController.move(state.player, dx, dy, state.areaWidth, state.areaHeight)
        )
    }

    /**
     * Intenta disparar (HU-02 / T04). Lo usan el botón y el disparo automático,
     * así ambos respetan el mismo límite de frecuencia.
     * @return true si se creó un proyectil.
     */
    fun shoot(): Boolean {
        if (!canPlay()) return false
        if (!bulletController.canShoot(elapsed, lastShotAt, state.bullets.size)) return false

        val bullet = bulletController.create(
            id = nextId++,
            player = state.player,
            areaWidth = state.areaWidth,
            areaHeight = state.areaHeight,
            speedRatio = state.bulletSpeedRatio,
        )
        lastShotAt = elapsed
        state = state.copy(bullets = state.bullets + bullet, shotsFired = state.shotsFired + 1)
        return true
    }

    /** Activa o desactiva el disparo automático (HU-02 / T05). */
    fun setAutoFire(enabled: Boolean) {
        state = state.copy(autoFire = enabled)
    }

    /** Cambia la velocidad de los próximos proyectiles (HU-02 / T07). */
    fun setBulletSpeedRatio(ratio: Float) {
        state = state.copy(
            bulletSpeedRatio = ratio.coerceIn(config.minBulletSpeedRatio, config.maxBulletSpeedRatio)
        )
    }

    /**
     * Avanza la partida un cuadro.
     * @param deltaSeconds segundos desde el cuadro anterior. Mover según el tiempo
     * (y no un número fijo de píxeles por cuadro) hace que la velocidad sea igual
     * en teléfonos de 60 Hz y de 120 Hz.
     */
    fun update(deltaSeconds: Float) {
        if (!canPlay()) return
        val dt = deltaSeconds.coerceIn(0f, config.maxDeltaTime)
        elapsed += dt

        // 1. Enemigos: bajar, retirar los que salieron y generar nuevos.
        var enemies = state.enemies
            .map { enemyController.move(it, dt) }
            .filterNot { enemyController.isOutOfArea(it, state.areaHeight) }
        spawnTimer += dt
        if (spawnTimer >= config.enemySpawnInterval) {
            spawnTimer -= config.enemySpawnInterval
            enemies = enemies + enemyController.spawn(nextId++, state.areaWidth, state.areaHeight)
        }

        // 2. Proyectiles: subir y retirar los inactivos o fuera de pantalla (HU-02 / T08).
        val bullets = state.bullets
            .map { bulletController.move(it, dt) }
            .filter { it.active && !bulletController.isOutOfArea(it) }

        state = state.copy(enemies = enemies, bullets = bullets)

        // 3. Disparo automático (HU-02 / T05).
        if (state.autoFire && elapsed - lastShotAt >= config.autoFireInterval) {
            shoot()
        }
    }

    private fun canPlay(): Boolean = state.isReady && state.status == GameStatus.PLAYING
}
