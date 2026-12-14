package com.example.spaceshooter.model

/**
 * Proyectil disparado por la nave (HU-02 / T01).
 *
 * @param speed velocidad hacia arriba en píxeles por segundo.
 * @param active false cuando el proyectil ya impactó (lo usará HU-03) y debe retirarse.
 */
data class Bullet(
    val id: Long,
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val speed: Float,
    val active: Boolean = true,
)
