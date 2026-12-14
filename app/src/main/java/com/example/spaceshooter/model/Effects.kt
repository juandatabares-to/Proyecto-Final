package com.example.spaceshooter.model

/** Explosión animada al destruir un enemigo (HU-03 / T08, HU-11 / T03). */
data class Explosion(
    val id: Long,
    val centerX: Float,
    val centerY: Float,
    val maxRadius: Float,
    val duration: Float,
    val elapsed: Float = 0f,
) {
    /** Avance de 0 a 1. */
    val progress: Float get() = (elapsed / duration).coerceIn(0f, 1f)
    val isFinished: Boolean get() = elapsed >= duration
}

/** Estrella del fondo animado (HU-11 / T01). */
data class Star(val x: Float, val y: Float, val radius: Float, val speed: Float)
