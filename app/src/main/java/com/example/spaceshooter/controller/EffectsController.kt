package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.model.Explosion
import com.example.spaceshooter.model.Star
import kotlin.random.Random

/** Fondo de estrellas y explosiones (HU-11 / T01, T03). */
class EffectsController(
    private val config: GameConfig,
    private val random: Random,
) {

    /** Estrellas repartidas por toda la pantalla; las más grandes se mueven más rápido (paralaje). */
    fun createStars(areaWidth: Float, areaHeight: Float): List<Star> =
        List(config.starCount) {
            val depth = random.nextFloat()
            Star(
                x = random.nextFloat() * areaWidth,
                y = random.nextFloat() * areaHeight,
                radius = 1f + depth * 2.5f,
                speed = areaHeight * (0.03f + depth * 0.12f),
            )
        }

    /** Las estrellas bajan y al salir por abajo vuelven a aparecer arriba (sin crear objetos nuevos de más). */
    fun moveStars(stars: List<Star>, dt: Float, areaWidth: Float, areaHeight: Float): List<Star> =
        stars.map { star ->
            val y = star.y + star.speed * dt
            if (y > areaHeight) star.copy(x = random.nextFloat() * areaWidth, y = 0f) else star.copy(y = y)
        }

    fun createExplosion(id: Long, centerX: Float, centerY: Float, size: Float): Explosion =
        Explosion(id, centerX, centerY, maxRadius = size * 0.9f, duration = config.explosionDuration)

    fun updateExplosions(explosions: List<Explosion>, dt: Float): List<Explosion> =
        explosions.map { it.copy(elapsed = it.elapsed + dt) }.filterNot { it.isFinished }
}
