package com.example.spaceshooter.model

/** Resultado de una partida terminada (HU-12 / T02). */
data class GameRecord(
    val dateMillis: Long,
    val score: Int,
    val level: Int,
    val enemiesDestroyed: Int,
    val durationSeconds: Int,
    val victory: Boolean = false,
)

/** Estadísticas calculadas a partir del historial (HU-12 / T06). */
data class Statistics(
    val gamesPlayed: Int = 0,
    val bestScore: Int = 0,
    val maxLevel: Int = 0,
    val totalEnemies: Int = 0,
    val victories: Int = 0,
) {
    companion object {
        fun from(records: List<GameRecord>) = Statistics(
            gamesPlayed = records.size,
            bestScore = records.maxOfOrNull { it.score } ?: 0,
            maxLevel = records.maxOfOrNull { it.level } ?: 0,
            totalEnemies = records.sumOf { it.enemiesDestroyed },
            victories = records.count { it.victory },
        )

        /** Clasificación de mayor a menor puntaje (HU-05 / T07, HU-12 / T07). */
        fun ranking(records: List<GameRecord>, limit: Int = 10): List<GameRecord> =
            records.sortedWith(compareByDescending<GameRecord> { it.score }.thenBy { it.dateMillis })
                .take(limit)
    }
}

/** Preferencias del jugador (HU-11 / T06, HU-02 / T07). */
data class Settings(
    val musicEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val bulletSpeedRatio: Float = 0.9f,
)
