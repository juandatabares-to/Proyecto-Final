package com.example.spaceshooter.controller

import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.MovementPattern
import kotlin.math.abs
import kotlin.math.min
import kotlin.math.sign

/** Mueve a los enemigos según su patrón (HU-06 / T03–T06). */
class EnemyController {

    /**
     * @param dt segundos desde el cuadro anterior.
     * @param targetX centro horizontal de la nave (lo usan los perseguidores).
     */
    fun move(enemy: Enemy, dt: Float, areaWidth: Float, targetX: Float): Enemy {
        val flash = (enemy.hitFlash - dt).coerceAtLeast(0f)
        val newY = enemy.y + enemy.vy * dt
        return when (enemy.type.movement) {
            // T03: solo baja.
            MovementPattern.VERTICAL -> enemy.copy(y = newY, hitFlash = flash)

            // T04 y T05: se mueve de lado a lado y rebota en los bordes.
            MovementPattern.HORIZONTAL, MovementPattern.DIAGONAL -> {
                var x = enemy.x + enemy.vx * dt
                var vx = enemy.vx
                if (x < 0f) {
                    x = 0f; vx = abs(vx)
                } else if (x > areaWidth - enemy.width) {
                    x = areaWidth - enemy.width; vx = -abs(vx)
                }
                enemy.copy(x = x, y = newY, vx = vx, hitFlash = flash)
            }

            // T06: ajusta su trayectoria hacia la nave, con una velocidad lateral máxima.
            MovementPattern.CHASER -> {
                val dx = targetX - enemy.centerX
                val maxSpeed = areaWidth * 0.3f
                val step = sign(dx) * min(abs(dx) * 2f, maxSpeed) * dt
                val x = (enemy.x + step).coerceIn(0f, areaWidth - enemy.width)
                enemy.copy(x = x, y = newY, hitFlash = flash)
            }
        }
    }

    fun isOutOfArea(enemy: Enemy, areaHeight: Float): Boolean = enemy.y > areaHeight
}
