package com.example.spaceshooter.model

/**
 * Nave del jugador.
 *
 * (x, y) es la esquina superior izquierda, en píxeles de pantalla.
 * Se agregan width y height (antes solo tenía X e Y) porque el sistema de
 * disparos necesita conocer el centro de la nave y el de colisiones (HU-03)
 * necesitará su área.
 */
data class Player(
    val x: Float = 0f,
    val y: Float = 0f,
    val width: Float = 0f,
    val height: Float = 0f,
) {
    /** Centro horizontal: desde aquí salen los proyectiles. */
    val centerX: Float get() = x + width / 2f
}
