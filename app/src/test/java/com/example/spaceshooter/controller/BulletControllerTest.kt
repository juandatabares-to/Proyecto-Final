package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.model.Player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BulletControllerTest {

    private val config = GameConfig()
    private val controller = BulletController(config)
    private val player = Player(x = 100f, y = 1500f, width = 120f, height = 120f)
    private var id = 0L
    private fun create(w: Float = 1080f, h: Float = 1920f, triple: Boolean = false) =
        controller.create(player, w, h, 1f, triple) { id++ }

    @Test
    fun `el proyectil nace centrado sobre la punta de la nave`() {
        val bullet = create().single()
        assertEquals(player.centerX, bullet.x + bullet.width / 2f, 0.01f)
        assertEquals(player.y, bullet.y + bullet.height, 0.01f)
    }

    @Test
    fun `el proyectil sube segun su velocidad y el tiempo`() {
        val bullet = create().single() // 1920 px/s
        assertEquals(bullet.y - 960f, controller.move(bullet, 0.5f).y, 0.01f)
    }

    @Test
    fun `el tamano del proyectil es proporcional a la pantalla`() {
        val small = create(540f, 960f).single()
        val big = create().single()
        assertEquals(small.width * 2f, big.width, 0.01f)
        assertEquals(small.height * 2f, big.height, 0.01f)
    }

    @Test
    fun `el disparo triple crea tres proyectiles en abanico con ids distintos`() {
        val bullets = create(triple = true)
        assertEquals(3, bullets.size)
        assertTrue(bullets[0].vx < 0f && bullets[1].vx == 0f && bullets[2].vx > 0f)
        assertEquals(3, bullets.map { it.id }.toSet().size)
    }

    @Test
    fun `fuera del area cuando sale por arriba o por los lados`() {
        val bullet = create().single()
        assertFalse(controller.isOutOfArea(bullet.copy(y = -bullet.height + 1f), 1080f))
        assertTrue(controller.isOutOfArea(bullet.copy(y = -bullet.height - 1f), 1080f))
        assertTrue(controller.isOutOfArea(bullet.copy(x = 1081f), 1080f))
        assertTrue(controller.isOutOfArea(bullet.copy(x = -bullet.width - 1f), 1080f))
    }

    @Test
    fun `canShoot respeta el tiempo minimo y el maximo de proyectiles`() {
        assertTrue(controller.canShoot(0f, Float.NEGATIVE_INFINITY, 0))
        assertFalse(controller.canShoot(1.1f, 1.0f, 0))
        assertTrue(controller.canShoot(1.3f, 1.0f, 0))
        assertFalse(controller.canShoot(5f, 1.0f, config.maxBullets))
        assertTrue(controller.canShoot(1.15f, 1.0f, 0, cooldown = config.rapidFireCooldown))
    }
}
