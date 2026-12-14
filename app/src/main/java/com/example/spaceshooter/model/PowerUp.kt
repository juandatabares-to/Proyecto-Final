package com.example.spaceshooter.model

/**
 * Mejoras que puede recoger la nave (HU-08).
 * @param duration segundos que dura el efecto (0 = efecto inmediato o hasta usarse).
 */
enum class PowerUpType(val displayName: String, val duration: Float) {
    SHIELD("Escudo", 10f),        // absorbe un impacto
    TRIPLE_SHOT("Triple", 8f),    // dispara tres proyectiles en abanico
    RAPID_FIRE("Rápido", 8f),     // reduce el tiempo entre disparos
    EXTRA_LIFE("Vida", 0f),       // suma una vida al instante
}

/** Objeto especial que cae y se recoge al tocarlo. */
data class PowerUp(
    val id: Long,
    val type: PowerUpType,
    override val x: Float,
    override val y: Float,
    val size: Float,
    val vy: Float,
) : GameObject {
    override val width: Float get() = size
    override val height: Float get() = size
}
