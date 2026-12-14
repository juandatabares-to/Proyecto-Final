package com.example.spaceshooter.model

/** Patrones de movimiento de los enemigos (HU-06 / T03–T06). */
enum class MovementPattern { VERTICAL, HORIZONTAL, DIAGONAL, CHASER }

/**
 * Tipos de enemigo y sus características (HU-06 / T01, T02).
 *
 * @param sizeRatio tamaño como fracción del ancho de pantalla.
 * @param speedRatio velocidad de descenso como fracción del alto por segundo.
 * @param health impactos necesarios para destruirlo (T07).
 * @param damage vidas que quita al chocar con la nave.
 * @param points puntos que otorga al destruirlo (HU-05 / T02).
 */
enum class EnemyType(
    val displayName: String,
    val sizeRatio: Float,
    val speedRatio: Float,
    val health: Int,
    val damage: Int,
    val points: Int,
    val movement: MovementPattern,
) {
    BASIC("Básico", 0.10f, 0.25f, 1, 1, 10, MovementPattern.VERTICAL),
    FAST("Rápido", 0.08f, 0.45f, 1, 1, 20, MovementPattern.VERTICAL),
    TANK("Resistente", 0.14f, 0.15f, 3, 1, 50, MovementPattern.VERTICAL),
    ZIGZAG("Zigzag", 0.10f, 0.12f, 1, 1, 25, MovementPattern.HORIZONTAL),
    DIAGONAL("Diagonal", 0.09f, 0.28f, 2, 1, 30, MovementPattern.DIAGONAL),
    CHASER("Perseguidor", 0.09f, 0.22f, 2, 1, 40, MovementPattern.CHASER),
}
