package com.example.spaceshooter.game

import com.example.spaceshooter.model.GameStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlin.random.Random

/** Pruebas del sistema de disparos (HU-02) dentro de una partida. */
class GameManagerTest {

    private lateinit var manager: GameManager

    @Before
    fun setUp() {
        manager = GameManager(random = Random(42))
        manager.onAreaSizeChanged(1080f, 1920f)
        manager.startGame()
    }

    private fun advance(seconds: Float, step: Float = 0.05f) {
        repeat((seconds / step).toInt()) { manager.update(step) }
    }

    @Test
    fun `la app empieza en el menu y no se dispara`() {
        val fresh = GameManager()
        fresh.onAreaSizeChanged(1080f, 1920f)
        assertEquals(GameStatus.MENU, fresh.state.status)
        assertFalse(fresh.shoot())
    }

    @Test
    fun `disparar agrega un proyectil al estado`() {
        assertTrue(manager.shoot())
        assertEquals(1, manager.state.bullets.size)
        assertEquals(1, manager.state.shotsFired)
    }

    @Test
    fun `no se puede disparar dos veces seguidas sin esperar`() {
        assertTrue(manager.shoot())
        assertFalse(manager.shoot())
        advance(0.3f)
        assertTrue(manager.shoot())
    }

    @Test
    fun `los proyectiles suben`() {
        manager.shoot()
        val y0 = manager.state.bullets.first().y
        manager.update(0.016f)
        assertTrue(manager.state.bullets.first().y < y0)
    }

    @Test
    fun `los proyectiles se eliminan al salir de la pantalla`() {
        manager.setStateForTest { it.copy(enemies = emptyList()) }
        manager.shoot()
        repeat(40) {
            manager.setStateForTest { it.copy(enemies = emptyList()) }  // que ningún enemigo lo intercepte
            manager.update(0.05f)
        }
        assertTrue(manager.state.bullets.isEmpty())
    }

    @Test
    fun `nunca hay mas proyectiles que el maximo`() {
        val m = GameManager(GameConfig(fireCooldown = 0f, maxBullets = 3))
        m.onAreaSizeChanged(1080f, 1920f)
        m.startGame()
        repeat(10) { m.shoot() }
        assertEquals(3, m.state.bullets.size)
    }

    @Test
    fun `el disparo automatico dispara periodicamente`() {
        manager.setAutoFire(true)
        advance(1f)  // intervalo 0.35 s → disparos cerca de 0.05, 0.40 y 0.75 s
        assertEquals(3, manager.state.shotsFired)
    }

    @Test
    fun `sin disparo automatico no se dispara solo`() {
        advance(2f)
        assertEquals(0, manager.state.shotsFired)
    }

    @Test
    fun `la velocidad de proyectil se limita al rango permitido`() {
        manager.setBulletSpeedRatio(99f)
        assertEquals(manager.config.maxBulletSpeedRatio, manager.state.bulletSpeedRatio, 0.001f)
        manager.setBulletSpeedRatio(0f)
        assertEquals(manager.config.minBulletSpeedRatio, manager.state.bulletSpeedRatio, 0.001f)
    }

    @Test
    fun `mayor velocidad hace que el proyectil suba mas rapido`() {
        manager.setBulletSpeedRatio(0.5f)
        manager.shoot()
        val slow = manager.state.bullets.first().speed
        advance(0.3f)
        manager.setBulletSpeedRatio(1.5f)
        manager.shoot()
        val fast = manager.state.bullets.last().speed
        assertTrue(fast > slow)
    }

    @Test
    fun `los enemigos aparecen dentro del ancho de pantalla`() {
        manager.setStateForTest { it.copy(invulnerableTime = 100f) }
        advance(10f)
        manager.state.enemies.forEach {
            assertTrue(it.x >= 0f && it.x + it.width <= manager.state.areaWidth)
        }
    }
}
