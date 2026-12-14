package com.example.spaceshooter.model

/**
 * Puntuación (HU-05 / T01).
 * @param current puntos de la partida actual.
 * @param best récord: el mayor puntaje conocido (de partidas guardadas o de esta).
 */
data class Score(val current: Int = 0, val best: Int = 0) {
    fun add(points: Int): Score {
        val newCurrent = current + points
        return copy(current = newCurrent, best = maxOf(best, newCurrent))
    }

    /** Nueva partida: el marcador vuelve a 0 pero el récord se conserva (criterio HU-05). */
    fun reset(): Score = copy(current = 0)

    val isNewRecord: Boolean get() = current > 0 && current >= best
}
