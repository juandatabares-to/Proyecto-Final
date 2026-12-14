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

    @Test
    fun `el proyectil nace centrado sobre la punta de la nave`() {
        val bullet = controller.create(1, player, 1080f, 1920f, 1f)
        assertEquals(player.centerX, bullet.x + bullet.width / 2f, 0.01f)
        assertEquals(player.y, bullet.y + bullet.height, 0.01f)
    }

    @Test
    fun `el proyectil sube segun su velocidad y el tiempo`() {
        val bullet = controller.create(1, player, 1080f, 1920f, 1f) // 1920 px/s
        val moved = controller.move(bullet, 0.5f)
        assertEquals(bullet.y - 960f, moved.y, 0.01f)
    }

    @Test
    fun `el tamano del proyectil es proporcional a la pantalla`() {
        val small = controller.create(1, player, 540f, 960f, 1f)
        val big = controller.create(2, player, 1080f, 1920f, 1f)
        assertEquals(small.width * 2f, big.width, 0.01f)
        assertEquals(small.height * 2f, big.height, 0.01f)
    }

    @Test
    fun `fuera del area solo cuando el borde inferior supera el borde superior`() {
        val bullet = controller.create(1, player, 1080f, 1920f, 1f)
        assertFalse(controller.isOutOfArea(bullet.copy(y = -bullet.height + 1f)))
        assertTrue(controller.isOutOfArea(bullet.copy(y = -bullet.height - 1f)))
    }

    @Test
    fun `canShoot respeta el tiempo minimo y el maximo de proyectiles`() {
        assertTrue(controller.canShoot(now = 0f, lastShotAt = Float.NEGATIVE_INFINITY, activeBullets = 0))
        assertFalse(controller.canShoot(now = 1.1f, lastShotAt = 1.0f, activeBullets = 0))
        assertTrue(controller.canShoot(now = 1.3f, lastShotAt = 1.0f, activeBullets = 0))
        assertFalse(controller.canShoot(now = 5f, lastShotAt = 1.0f, activeBullets = config.maxBullets))
    }
}
