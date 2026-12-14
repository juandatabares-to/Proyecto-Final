package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlayerControllerTest {

    private val controller = PlayerController(GameConfig())
    private val w = 1080f
    private val h = 1920f

    @Test
    fun `la nave aparece centrada en la parte inferior`() {
        val player = controller.create(w, h)
        assertEquals(w / 2f, player.centerX, 0.01f)
        assertTrue(player.y > h / 2f)
    }

    @Test
    fun `la nave no sale por los lados`() {
        val player = controller.create(w, h)
        assertEquals(0f, controller.move(player, -5000f, 0f, w, h).x, 0.01f)
        assertEquals(w - player.width, controller.move(player, 5000f, 0f, w, h).x, 0.01f)
    }

    @Test
    fun `la nave no sale por abajo ni sube de la mitad`() {
        val player = controller.create(w, h)
        assertEquals(h - player.height, controller.move(player, 0f, 5000f, w, h).y, 0.01f)
        assertEquals(h / 2f, controller.move(player, 0f, -5000f, w, h).y, 0.01f)
    }
}
