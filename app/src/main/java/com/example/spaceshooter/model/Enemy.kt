package com.example.spaceshooter.model

/**
 * Enemigo básico que desciende verticalmente.
 *
 * @param id identificador único (permite eliminar un enemigo concreto en HU-03).
 * @param speed velocidad de descenso en píxeles por segundo.
 */
data class Enemy(
    val id: Long,
    val x: Float,
    val y: Float,
    val width: Float,
    val height: Float,
    val speed: Float,
)
