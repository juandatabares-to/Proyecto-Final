package com.example.spaceshooter.ui

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.example.spaceshooter.model.Bullet
import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.GameState
import com.example.spaceshooter.model.Player

private val BackgroundColor = Color(0xFF05051A)
private val PlayerColor = Color(0xFF4DD0E1)
private val EnemyColor = Color(0xFFE53935)
private val BulletColor = Color(0xFFFFEB3B)

/** Solo dibuja: no cambia el estado ni contiene reglas del juego. */
@Composable
fun GameCanvas(state: GameState, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        drawRect(BackgroundColor)
        if (!state.isReady) return@Canvas
        state.enemies.forEach { drawEnemy(it) }
        state.bullets.forEach { drawBullet(it) }   // HU-02 / T06
        drawPlayer(state.player)
    }
}

private fun DrawScope.drawPlayer(player: Player) {
    val ship = Path().apply {
        moveTo(player.centerX, player.y)                       // punta
        lineTo(player.x + player.width, player.y + player.height)
        lineTo(player.x, player.y + player.height)
        close()
    }
    drawPath(ship, PlayerColor)
}

private fun DrawScope.drawEnemy(enemy: Enemy) {
    drawRect(EnemyColor, topLeft = Offset(enemy.x, enemy.y), size = Size(enemy.width, enemy.height))
}

private fun DrawScope.drawBullet(bullet: Bullet) {
    drawRoundRect(
        color = BulletColor,
        topLeft = Offset(bullet.x, bullet.y),
        size = Size(bullet.width, bullet.height),
        cornerRadius = CornerRadius(bullet.width / 2f),
    )
}
