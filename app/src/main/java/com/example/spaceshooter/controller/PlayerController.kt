package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.model.Box
import com.example.spaceshooter.model.Player

/** Crea la nave y la mueve sin dejarla salir del área de juego. */
class PlayerController(private val config: GameConfig) {

    /** Nave centrada en la parte inferior; su tamaño depende del ancho de pantalla. */
    fun create(areaWidth: Float, areaHeight: Float): Player {
        val size = areaWidth * config.playerWidthRatio
        return Player(
            x = (areaWidth - size) / 2f,
            y = areaHeight - size - areaHeight * config.playerBottomMarginRatio,
            width = size,
            height = size,
        )
    }

    /** Limita la nave horizontalmente a la pantalla y verticalmente a la mitad inferior. */
    fun move(player: Player, dx: Float, dy: Float, areaWidth: Float, areaHeight: Float): Player {
        val minY = areaHeight * config.playerMinYRatio
        val maxY = (areaHeight - player.height).coerceAtLeast(minY)
        return player.copy(
            x = (player.x + dx).coerceIn(0f, areaWidth - player.width),
            y = (player.y + dy).coerceIn(minY, maxY),
        )
    }

    /** Área de colisión: más pequeña que el dibujo, porque la nave es un triángulo (HU-03 / T01). */
    fun hitbox(player: Player): Box = player.bounds.shrink(config.playerHitboxShrink)
}
