package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.model.PowerUp
import com.example.spaceshooter.model.PowerUpType
import kotlin.random.Random

/** Aparición, movimiento y efectos de los power-ups (HU-08). */
class PowerUpController(
    private val config: GameConfig,
    private val random: Random,
) {

    /** Al destruir un enemigo hay una probabilidad de que suelte una mejora. */
    fun maybeDrop(centerX: Float, centerY: Float, id: Long, areaWidth: Float, areaHeight: Float): PowerUp? {
        if (random.nextFloat() >= config.powerUpDropChance) return null
        val type = PowerUpType.entries[random.nextInt(PowerUpType.entries.size)]
        return create(type, centerX, centerY, id, areaWidth, areaHeight)
    }

    fun create(type: PowerUpType, centerX: Float, centerY: Float, id: Long, areaWidth: Float, areaHeight: Float): PowerUp {
        val size = areaWidth * config.powerUpSizeRatio
        return PowerUp(
            id = id,
            type = type,
            x = (centerX - size / 2f).coerceIn(0f, areaWidth - size),
            y = centerY - size / 2f,
            size = size,
            vy = areaHeight * config.powerUpSpeedRatio,
        )
    }

    fun move(powerUp: PowerUp, dt: Float): PowerUp = powerUp.copy(y = powerUp.y + powerUp.vy * dt)

    fun isOutOfArea(powerUp: PowerUp, areaHeight: Float): Boolean = powerUp.y > areaHeight

    /** Resta tiempo a los efectos activos y quita los que terminaron. */
    fun tick(active: Map<PowerUpType, Float>, dt: Float): Map<PowerUpType, Float> =
        active.mapValues { it.value - dt }.filterValues { it > 0f }
}
