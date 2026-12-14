package com.example.spaceshooter.model

/**
 * Jefe final (HU-09 / T01).
 *
 * @param phase fase de combate 1, 2 o 3 según su vida (T05).
 * @param entering true mientras baja a su posición; no recibe daño ni ataca.
 * @param attackTimer segundos que faltan para el próximo ataque.
 */
data class Boss(
    override val x: Float,
    override val y: Float,
    override val width: Float,
    override val height: Float,
    val maxHealth: Int,
    val health: Int = maxHealth,
    val vx: Float,
    val targetY: Float,
    val phase: Int = 1,
    val entering: Boolean = true,
    val attackTimer: Float = 1.5f,
    val hitFlash: Float = 0f,
) : GameObject {
    val healthFraction: Float get() = (health.toFloat() / maxHealth).coerceIn(0f, 1f)
    val isDefeated: Boolean get() = health <= 0
    val centerX: Float get() = x + width / 2f

    /** Punto débil: el núcleo en la parte inferior central recibe el doble de daño (T06). */
    val weakPoint: Box
        get() = Box(x + width * 0.4f, y + height * 0.65f, width * 0.2f, height * 0.35f)
}
