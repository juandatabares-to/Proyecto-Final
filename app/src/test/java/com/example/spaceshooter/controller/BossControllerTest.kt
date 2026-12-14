package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.game.Levels
import com.example.spaceshooter.model.Player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BossControllerTest {

    private val controller = BossController(GameConfig())
    private val w = 1080f
    private val h = 1920f
    private val player = Player(500f, 1500f, 120f, 120f)
    private var id = 0L

    private fun readyBoss() = controller.create(Levels.get(1), w, h).copy(entering = false, attackTimer = 0f)

    @Test
    fun `el jefe entra desde arriba y se detiene en su posicion`() {
        var boss = controller.create(Levels.get(1), w, h)
        assertTrue(boss.y < 0f)
        repeat(200) { boss = controller.move(boss, 0.05f, w, h) }
        assertFalse(boss.entering)
        assertEquals(boss.targetY, boss.y, 0.01f)
    }

    @Test
    fun `la fase cambia segun la vida`() {
        val boss = readyBoss()
        assertEquals(1, controller.phaseFor(boss))
        assertEquals(2, controller.phaseFor(boss.copy(health = boss.maxHealth / 2)))
        assertEquals(3, controller.phaseFor(boss.copy(health = 1)))
    }

    @Test
    fun `cada fase tiene un patron de ataque distinto`() {
        val boss = readyBoss()
        val p1 = controller.attack(boss, player, w, h) { id++ }.second
        val p2 = controller.attack(boss.copy(health = boss.maxHealth / 2), player, w, h) { id++ }.second
        val p3 = controller.attack(boss.copy(health = 1), player, w, h) { id++ }.second
        assertEquals(1, p1.size)
        assertEquals(3, p2.size)
        assertEquals(6, p3.size)
        assertTrue(p1.single().vy > 0f)
    }

    @Test
    fun `no ataca mientras entra ni antes de tiempo`() {
        val entering = controller.create(Levels.get(1), w, h).copy(attackTimer = 0f)
        assertTrue(controller.attack(entering, player, w, h) { id++ }.second.isEmpty())
        assertTrue(controller.attack(readyBoss().copy(attackTimer = 1f), player, w, h) { id++ }.second.isEmpty())
    }

    @Test
    fun `despues de atacar reinicia el temporizador`() {
        val (boss, _) = controller.attack(readyBoss(), player, w, h) { id++ }
        assertEquals(controller.attackInterval(1), boss.attackTimer, 0.001f)
    }
}
