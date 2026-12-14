package com.example.spaceshooter.model

/** Rectángulo de colisión (HU-03 / T01). */
data class Box(val left: Float, val top: Float, val width: Float, val height: Float) {
    val right: Float get() = left + width
    val bottom: Float get() = top + height
    val centerX: Float get() = left + width / 2f
    val centerY: Float get() = top + height / 2f

    /** Rectángulo reducido en cada lado una fracción de su tamaño (0.2 = 20 %). */
    fun shrink(fraction: Float): Box {
        val dx = width * fraction
        val dy = height * fraction
        return Box(left + dx, top + dy, width - 2 * dx, height - 2 * dy)
    }
}

/** Todo objeto del juego que ocupa un área en pantalla. */
interface GameObject {
    val x: Float
    val y: Float
    val width: Float
    val height: Float

    val bounds: Box get() = Box(x, y, width, height)
}
