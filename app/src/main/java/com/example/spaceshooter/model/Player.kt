package com.example.spaceshooter.model

/**
 * Nave del jugador. (x, y) es la esquina superior izquierda, en píxeles.
 */
data class Player(
    override val x: Float = 0f,
    override val y: Float = 0f,
    override val width: Float = 0f,
    override val height: Float = 0f,
) : GameObject {
    val centerX: Float get() = x + width / 2f
    val centerY: Float get() = y + height / 2f
}
