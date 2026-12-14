package com.example.spaceshooter.model

/**
 * Proyectil de la nave (HU-02 / T01).
 *
 * @param speed velocidad hacia arriba en px/s.
 * @param vx velocidad horizontal en px/s (disparo triple, HU-08).
 * @param active false cuando ya impactó: se retira en el siguiente cuadro (HU-03 / T06).
 */
data class Bullet(
    val id: Long,
    override val x: Float,
    override val y: Float,
    override val width: Float,
    override val height: Float,
    val speed: Float,
    val vx: Float = 0f,
    val damage: Int = 1,
    val active: Boolean = true,
) : GameObject
