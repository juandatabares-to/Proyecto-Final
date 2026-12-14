package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.game.LevelConfig
import com.example.spaceshooter.model.Boss
import com.example.spaceshooter.model.EnemyBullet
import com.example.spaceshooter.model.Player
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

/** Movimiento, fases y ataques del jefe (HU-09 / T02, T04, T05). */
class BossController(private val config: GameConfig) {

    /** El jefe nace arriba, fuera de la pantalla, y baja hasta su posición. */
    fun create(level: LevelConfig, areaWidth: Float, areaHeight: Float): Boss {
        val width = areaWidth * config.bossWidthRatio
        val height = width * 0.5f
        return Boss(
            x = (areaWidth - width) / 2f,
            y = -height,
            width = width,
            height = height,
            maxHealth = level.bossHealth,
            vx = areaWidth * 0.18f * level.speedMultiplier,
            targetY = areaHeight * config.bossTopRatio,
        )
    }

    /** T05: la fase depende de la vida restante: 1 (>66 %), 2 (>33 %) o 3. */
    fun phaseFor(boss: Boss): Int = when {
        boss.healthFraction > 0.66f -> 1
        boss.healthFraction > 0.33f -> 2
        else -> 3
    }

    /** Entrada, movimiento de lado a lado (más rápido en fases altas) y temporizador de ataque. */
    fun move(boss: Boss, dt: Float, areaWidth: Float, areaHeight: Float): Boss {
        val flash = (boss.hitFlash - dt).coerceAtLeast(0f)
        if (boss.entering) {
            val y = boss.y + areaHeight * 0.15f * dt
            return if (y >= boss.targetY) boss.copy(y = boss.targetY, entering = false, hitFlash = flash)
            else boss.copy(y = y, hitFlash = flash)
        }
        val phase = phaseFor(boss)
        val speedFactor = 1f + 0.35f * (phase - 1)
        var x = boss.x + boss.vx * speedFactor * dt
        var vx = boss.vx
        if (x < 0f) {
            x = 0f; vx = abs(vx)
        } else if (x > areaWidth - boss.width) {
            x = areaWidth - boss.width; vx = -abs(vx)
        }
        return boss.copy(x = x, vx = vx, phase = phase, attackTimer = boss.attackTimer - dt, hitFlash = flash)
    }

    /** Segundos entre ataques según la fase. */
    fun attackInterval(phase: Int): Float = when (phase) {
        1 -> 1.3f
        2 -> 1.0f
        else -> 0.7f
    }

    /**
     * T04: patrones de ataque.
     *  - Fase 1: un disparo dirigido a la nave.
     *  - Fase 2: abanico de 3 disparos.
     *  - Fase 3: abanico de 5 disparos + uno dirigido.
     * Devuelve el jefe con el temporizador reiniciado y los proyectiles nuevos.
     */
    fun attack(
        boss: Boss,
        player: Player,
        areaWidth: Float,
        areaHeight: Float,
        nextId: () -> Long,
    ): Pair<Boss, List<EnemyBullet>> {
        if (boss.entering || boss.attackTimer > 0f) return boss to emptyList()

        val size = areaWidth * config.bossBulletSizeRatio
        val speed = areaHeight * config.bossBulletSpeedRatio
        val originX = boss.centerX - size / 2f
        val originY = boss.y + boss.height

        fun bullet(vx: Float, vy: Float) = EnemyBullet(nextId(), originX, originY, size, size, vx, vy)

        fun aimed(): EnemyBullet {
            val dx = player.centerX - boss.centerX
            val dy = (player.centerY - originY).coerceAtLeast(1f)
            val length = sqrt(dx * dx + dy * dy)
            return bullet(speed * dx / length, speed * dy / length)
        }

        fun spread(count: Int, totalAngleDeg: Float): List<EnemyBullet> {
            val step = totalAngleDeg / (count - 1)
            return (0 until count).map { i ->
                val angle = Math.toRadians((-totalAngleDeg / 2f + step * i).toDouble())
                bullet((speed * sin(angle)).toFloat(), (speed * cos(angle)).toFloat())
            }
        }

        val phase = phaseFor(boss)
        val bullets = when (phase) {
            1 -> listOf(aimed())
            2 -> spread(3, 40f)
            else -> spread(5, 70f) + aimed()
        }
        return boss.copy(phase = phase, attackTimer = attackInterval(phase)) to bullets
    }

    fun moveBullet(bullet: EnemyBullet, dt: Float): EnemyBullet =
        bullet.copy(x = bullet.x + bullet.vx * dt, y = bullet.y + bullet.vy * dt)

    fun isBulletOutOfArea(bullet: EnemyBullet, areaWidth: Float, areaHeight: Float): Boolean =
        bullet.y > areaHeight || bullet.y + bullet.height < 0f ||
            bullet.x + bullet.width < 0f || bullet.x > areaWidth
}
