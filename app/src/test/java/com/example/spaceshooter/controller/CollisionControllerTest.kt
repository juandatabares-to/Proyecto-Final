package com.example.spaceshooter.controller

import com.example.spaceshooter.model.Boss
import com.example.spaceshooter.model.Box
import com.example.spaceshooter.model.Bullet
import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.EnemyType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CollisionControllerTest {

    private val collision = CollisionController()

    private fun enemy(id: Long, x: Float, y: Float, type: EnemyType = EnemyType.BASIC) =
        Enemy(id, type, x, y, 100f, 100f, vx = 0f, vy = 0f)

    private fun bullet(id: Long, x: Float, y: Float) = Bullet(id, x, y, 10f, 30f, speed = 1000f)

    @Test
    fun `rectangulos que se cruzan colisionan`() {
        assertTrue(collision.intersects(Box(0f, 0f, 10f, 10f), Box(5f, 5f, 10f, 10f)))
    }

    @Test
    fun `rectangulos separados o que solo se tocan en el borde no colisionan`() {
        assertFalse(collision.intersects(Box(0f, 0f, 10f, 10f), Box(20f, 0f, 10f, 10f)))
        assertFalse(collision.intersects(Box(0f, 0f, 10f, 10f), Box(10f, 0f, 10f, 10f)))
    }

    @Test
    fun `un proyectil destruye a un enemigo basico y queda inactivo`() {
        val r = collision.resolveBulletsVsEnemies(listOf(bullet(1, 50f, 50f)), listOf(enemy(10, 0f, 0f)))
        assertTrue(r.enemies.isEmpty())
        assertEquals(10L, r.destroyed.single().id)
        assertFalse(r.bullets.single().active)
    }

    @Test
    fun `un mismo proyectil no destruye a dos enemigos superpuestos`() {
        val r = collision.resolveBulletsVsEnemies(
            listOf(bullet(1, 50f, 50f)),
            listOf(enemy(10, 0f, 0f), enemy(11, 20f, 20f)),
        )
        assertEquals(1, r.destroyed.size)
        assertEquals(1, r.enemies.size)
    }

    @Test
    fun `un proyectil inactivo ya no hace dano`() {
        val r = collision.resolveBulletsVsEnemies(listOf(bullet(1, 50f, 50f).copy(active = false)), listOf(enemy(10, 0f, 0f)))
        assertTrue(r.destroyed.isEmpty())
    }

    @Test
    fun `los enemigos sin impacto no desaparecen`() {
        val r = collision.resolveBulletsVsEnemies(listOf(bullet(1, 500f, 500f)), listOf(enemy(10, 0f, 0f)))
        assertEquals(1, r.enemies.size)
        assertTrue(r.destroyed.isEmpty())
        assertTrue(r.bullets.single().active)
    }

    @Test
    fun `un enemigo resistente necesita tres impactos`() {
        var enemies = listOf(enemy(10, 0f, 0f, EnemyType.TANK))
        repeat(2) { i ->
            val r = collision.resolveBulletsVsEnemies(listOf(bullet(i.toLong(), 50f, 50f)), enemies)
            assertTrue(r.destroyed.isEmpty())
            enemies = r.enemies
        }
        assertEquals(1, enemies.single().health)
        val last = collision.resolveBulletsVsEnemies(listOf(bullet(9, 50f, 50f)), enemies)
        assertEquals(1, last.destroyed.size)
    }

    @Test
    fun `varios proyectiles y enemigos a la vez`() {
        val bullets = listOf(bullet(1, 50f, 50f), bullet(2, 250f, 50f), bullet(3, 450f, 50f), bullet(4, 900f, 900f))
        val enemies = listOf(enemy(10, 0f, 0f), enemy(11, 200f, 0f), enemy(12, 400f, 0f), enemy(13, 600f, 0f))
        val r = collision.resolveBulletsVsEnemies(bullets, enemies)
        assertEquals(setOf(10L, 11L, 12L), r.destroyed.map { it.id }.toSet())
        assertEquals(13L, r.enemies.single().id)
        assertEquals(3, r.bullets.count { !it.active })
    }

    @Test
    fun `detecta al enemigo que choca con la nave`() {
        val enemies = listOf(enemy(10, 0f, 0f), enemy(11, 500f, 500f))
        assertEquals(11L, collision.enemyHittingPlayer(enemies, Box(520f, 520f, 50f, 50f))?.id)
        assertNull(collision.enemyHittingPlayer(enemies, Box(900f, 900f, 50f, 50f)))
    }

    @Test
    fun `el punto debil del jefe recibe el doble de dano`() {
        val boss = Boss(0f, 0f, 400f, 200f, maxHealth = 10, vx = 0f, targetY = 0f, entering = false)
        val weak = boss.weakPoint
        val normalHit = collision.resolveBulletsVsBoss(listOf(bullet(1, 10f, 10f)), boss, 2)
        val weakHit = collision.resolveBulletsVsBoss(listOf(bullet(2, weak.centerX - 5f, weak.top)), boss, 2)
        assertEquals(9, normalHit.boss.health)
        assertEquals(8, weakHit.boss.health)
    }

    @Test
    fun `el jefe es inmune mientras entra`() {
        val boss = Boss(0f, 0f, 400f, 200f, maxHealth = 10, vx = 0f, targetY = 0f, entering = true)
        val r = collision.resolveBulletsVsBoss(listOf(bullet(1, 10f, 10f)), boss, 2)
        assertEquals(10, r.boss.health)
        assertTrue(r.bullets.single().active)
    }
}
