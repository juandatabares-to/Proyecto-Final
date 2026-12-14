package com.example.spaceshooter.controller

import com.example.spaceshooter.game.Levels
import com.example.spaceshooter.model.EnemyType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class EnemyTest {

    private val factory = EnemyFactory(Random(7))
    private val controller = EnemyController()
    private val w = 1080f
    private val h = 1920f

    @Test
    fun `existen al menos tres tipos con caracteristicas distintas`() {
        assertTrue(EnemyType.entries.size >= 3)
        assertEquals(EnemyType.entries.size, EnemyType.entries.map { Triple(it.speedRatio, it.health, it.points) }.toSet().size)
    }

    @Test
    fun `la fabrica nunca crea enemigos fuera del ancho de pantalla`() {
        repeat(500) { i ->
            val type = EnemyType.entries[i % EnemyType.entries.size]
            val e = factory.create(type, i.toLong(), w, h)
            assertTrue(e.x >= 0f && e.x + e.width <= w)
        }
    }

    @Test
    fun `la vida inicial depende del tipo`() {
        assertEquals(1, factory.create(EnemyType.BASIC, 1, w, h).health)
        assertEquals(3, factory.create(EnemyType.TANK, 2, w, h).health)
    }

    @Test
    fun `el tipo aleatorio respeta los pesos`() {
        val types = List(300) { factory.randomType(mapOf(EnemyType.FAST to 1)) }
        assertTrue(types.all { it == EnemyType.FAST })
        val mixed = List(1000) { factory.randomType(Levels.get(1).enemyWeights) }.groupingBy { it }.eachCount()
        assertTrue(mixed.getValue(EnemyType.BASIC) > mixed.getValue(EnemyType.FAST))
        assertTrue(EnemyType.TANK !in mixed)
    }

    @Test
    fun `el enemigo vertical solo baja`() {
        val e = factory.create(EnemyType.BASIC, 1, w, h)
        val moved = controller.move(e, 0.5f, w, 0f)
        assertEquals(e.x, moved.x, 0.01f)
        assertTrue(moved.y > e.y)
    }

    @Test
    fun `el enemigo horizontal rebota en los bordes`() {
        val e = factory.create(EnemyType.ZIGZAG, 1, w, h).copy(x = w - 100f, vx = 500f)
        val moved = controller.move(e, 0.5f, w, 0f)
        assertEquals(w - e.width, moved.x, 0.01f)
        assertTrue(moved.vx < 0f)
    }

    @Test
    fun `el perseguidor se acerca a la nave`() {
        val e = factory.create(EnemyType.CHASER, 1, w, h).copy(x = 0f)
        val moved = controller.move(e, 0.1f, w, targetX = 900f)
        assertTrue(moved.x > e.x)
    }

    @Test
    fun `la dificultad aumenta con cada nivel`() {
        Levels.all.zipWithNext { a, b ->
            assertTrue(b.spawnInterval < a.spawnInterval)
            assertTrue(b.speedMultiplier > a.speedMultiplier)
            assertTrue(b.bossHealth > a.bossHealth)
        }
    }
}
