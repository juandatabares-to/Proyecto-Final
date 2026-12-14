package com.example.spaceshooter.model

/**
 * Enemigo (HU-06 / T01).
 *
 * @param vx velocidad horizontal en px/s (positivo = derecha).
 * @param vy velocidad vertical en px/s (positivo = abajo).
 * @param health impactos que aún resiste.
 * @param hitFlash segundos que se dibuja en blanco después de recibir un impacto.
 */
data class Enemy(
    val id: Long,
    val type: EnemyType,
    override val x: Float,
    override val y: Float,
    override val width: Float,
    override val height: Float,
    val vx: Float,
    val vy: Float,
    val health: Int = type.health,
    val hitFlash: Float = 0f,
) : GameObject {
    val maxHealth: Int get() = type.health
    val points: Int get() = type.points
    val damage: Int get() = type.damage
    val centerX: Float get() = x + width / 2f
    val centerY: Float get() = y + height / 2f
    val isDestroyed: Boolean get() = health <= 0
}
