package com.example.spaceshooter.controller

import com.example.spaceshooter.game.LevelConfig
import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.EnemyType
import com.example.spaceshooter.model.MovementPattern
import kotlin.random.Random

/**
 * Centraliza la creación de enemigos (HU-06 / T08).
 * Para agregar un enemigo nuevo basta con añadirlo a EnemyType: la fábrica
 * calcula su tamaño, velocidad y dirección a partir de sus características.
 */
class EnemyFactory(private val random: Random) {

    /** Crea un enemigo justo encima de la pantalla y siempre dentro del ancho (criterio HU-06). */
    fun create(
        type: EnemyType,
        id: Long,
        areaWidth: Float,
        areaHeight: Float,
        speedMultiplier: Float = 1f,
    ): Enemy {
        val size = areaWidth * type.sizeRatio
        val direction = if (random.nextBoolean()) 1f else -1f
        val vx = when (type.movement) {
            MovementPattern.HORIZONTAL -> direction * areaWidth * 0.35f * speedMultiplier
            MovementPattern.DIAGONAL -> direction * areaWidth * 0.25f * speedMultiplier
            MovementPattern.VERTICAL, MovementPattern.CHASER -> 0f
        }
        return Enemy(
            id = id,
            type = type,
            x = random.nextFloat() * (areaWidth - size),
            y = -size,
            width = size,
            height = size,
            vx = vx,
            vy = areaHeight * type.speedRatio * speedMultiplier,
        )
    }

    /** Elige un tipo al azar respetando los pesos del nivel (HU-06 / T09). */
    fun randomType(weights: Map<EnemyType, Int>): EnemyType {
        val valid = weights.filterValues { it > 0 }
        require(valid.isNotEmpty()) { "El nivel debe tener al menos un tipo de enemigo" }
        var roll = random.nextInt(valid.values.sum())
        for ((type, weight) in valid) {
            if (roll < weight) return type
            roll -= weight
        }
        return valid.keys.last()
    }

    fun createForLevel(level: LevelConfig, id: Long, areaWidth: Float, areaHeight: Float): Enemy =
        create(randomType(level.enemyWeights), id, areaWidth, areaHeight, level.speedMultiplier)
}
