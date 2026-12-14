package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.model.Enemy
import kotlin.random.Random

/** Genera enemigos en posiciones horizontales aleatorias y los hace descender. */
class EnemyController(
    private val config: GameConfig,
    private val random: Random,
) {

    /** El enemigo nace justo encima de la pantalla y siempre dentro del ancho. */
    fun spawn(id: Long, areaWidth: Float, areaHeight: Float): Enemy {
        val size = areaWidth * config.enemySizeRatio
        return Enemy(
            id = id,
            x = random.nextFloat() * (areaWidth - size),
            y = -size,
            width = size,
            height = size,
            speed = areaHeight * config.enemySpeedRatio,
        )
    }

    /** dt = segundos desde el cuadro anterior. */
    fun move(enemy: Enemy, dt: Float): Enemy = enemy.copy(y = enemy.y + enemy.speed * dt)

    fun isOutOfArea(enemy: Enemy, areaHeight: Float): Boolean = enemy.y > areaHeight
}
