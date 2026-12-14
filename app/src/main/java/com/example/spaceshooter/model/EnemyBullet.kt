package com.example.spaceshooter.model

/** Proyectil disparado por el jefe hacia el jugador (HU-09 / T04). */
data class EnemyBullet(
    val id: Long,
    override val x: Float,
    override val y: Float,
    override val width: Float,
    override val height: Float,
    val vx: Float,
    val vy: Float,
) : GameObject
