package com.example.spaceshooter.data

import com.example.spaceshooter.model.GameRecord

/**
 * Convierte el historial a texto y de vuelta, para guardarlo en DataStore (HU-12 / T03).
 * Formato: una partida por línea, campos separados por ';'.
 *   fecha;puntaje;nivel;enemigos;duración;victoria
 * Es una clase sin Android para poder probarla con JUnit. Las líneas dañadas se ignoran.
 */
object GameRecordCodec {
    private const val SEPARATOR = ";"

    fun encode(records: List<GameRecord>): String = records.joinToString("\n") {
        listOf(it.dateMillis, it.score, it.level, it.enemiesDestroyed, it.durationSeconds, if (it.victory) 1 else 0)
            .joinToString(SEPARATOR)
    }

    fun decode(text: String?): List<GameRecord> {
        if (text.isNullOrBlank()) return emptyList()
        return text.lines().mapNotNull { line ->
            val p = line.split(SEPARATOR)
            if (p.size < 5) return@mapNotNull null
            GameRecord(
                dateMillis = p[0].toLongOrNull() ?: return@mapNotNull null,
                score = p[1].toIntOrNull() ?: return@mapNotNull null,
                level = p[2].toIntOrNull() ?: return@mapNotNull null,
                enemiesDestroyed = p[3].toIntOrNull() ?: return@mapNotNull null,
                durationSeconds = p[4].toIntOrNull() ?: return@mapNotNull null,
                victory = p.getOrNull(5) == "1",
            )
        }
    }
}
