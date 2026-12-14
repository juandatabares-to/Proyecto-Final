package com.example.spaceshooter.data

import com.example.spaceshooter.model.GameRecord
import com.example.spaceshooter.model.Score
import com.example.spaceshooter.model.Statistics
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PersistenceTest {

    private val records = listOf(
        GameRecord(1000L, 300, 1, 20, 60),
        GameRecord(2000L, 1500, 2, 45, 180),
        GameRecord(3000L, 4200, 3, 90, 400, victory = true),
    )

    @Test
    fun `el historial se guarda y se recupera igual`() {
        assertEquals(records, GameRecordCodec.decode(GameRecordCodec.encode(records)))
    }

    @Test
    fun `texto vacio o danado no rompe la app`() {
        assertTrue(GameRecordCodec.decode(null).isEmpty())
        assertTrue(GameRecordCodec.decode("").isEmpty())
        assertEquals(1, GameRecordCodec.decode("basura\n1;2;3;4;5;0\n1;x;3;4;5").size)
    }

    @Test
    fun `estadisticas del historial`() {
        val stats = Statistics.from(records)
        assertEquals(3, stats.gamesPlayed)
        assertEquals(4200, stats.bestScore)
        assertEquals(3, stats.maxLevel)
        assertEquals(155, stats.totalEnemies)
        assertEquals(1, stats.victories)
    }

    @Test
    fun `clasificacion de mayor a menor puntuacion`() {
        assertEquals(listOf(4200, 1500, 300), Statistics.ranking(records).map { it.score })
        assertEquals(2, Statistics.ranking(records, limit = 2).size)
    }

    @Test
    fun `el marcador se reinicia pero el record se conserva`() {
        val score = Score().add(100).add(50)
        assertEquals(150, score.current)
        assertEquals(150, score.best)
        assertTrue(score.isNewRecord)
        val next = score.reset().add(20)
        assertEquals(20, next.current)
        assertEquals(150, next.best)
        assertFalse(next.isNewRecord)
    }
}
