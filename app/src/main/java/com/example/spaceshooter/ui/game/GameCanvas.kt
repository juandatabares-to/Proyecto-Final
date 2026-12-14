package com.example.spaceshooter.ui.game

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.spaceshooter.model.Boss
import com.example.spaceshooter.model.Bullet
import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.EnemyBullet
import com.example.spaceshooter.model.EnemyType
import com.example.spaceshooter.model.Explosion
import com.example.spaceshooter.model.GameState
import com.example.spaceshooter.model.GameStatus
import com.example.spaceshooter.model.PowerUp
import com.example.spaceshooter.model.PowerUpType
import com.example.spaceshooter.model.Star
import com.example.spaceshooter.ui.theme.SpaceBackground
import kotlin.math.sin

private val PlayerColor = Color(0xFF4DD0E1)
private val FlameColor = Color(0xFFFF9800)
private val BulletColor = Color(0xFFFFEB3B)
private val EnemyBulletColor = Color(0xFFFF5252)
private val BossColor = Color(0xFF5E35B1)
private val BossDetail = Color(0xFF9575CD)

/** Color de cada tipo de enemigo; también lo usa la pantalla de instrucciones. */
fun enemyColor(type: EnemyType): Color = when (type) {
    EnemyType.BASIC -> Color(0xFFE53935)
    EnemyType.FAST -> Color(0xFFFF9800)
    EnemyType.TANK -> Color(0xFFAB47BC)
    EnemyType.ZIGZAG -> Color(0xFF66BB6A)
    EnemyType.DIAGONAL -> Color(0xFFD4E157)
    EnemyType.CHASER -> Color(0xFFEC407A)
}

fun powerUpColor(type: PowerUpType): Color = when (type) {
    PowerUpType.SHIELD -> Color(0xFF4FC3F7)
    PowerUpType.TRIPLE_SHOT -> Color(0xFFFFEB3B)
    PowerUpType.RAPID_FIRE -> Color(0xFFFF7043)
    PowerUpType.EXTRA_LIFE -> Color(0xFF66BB6A)
}

/**
 * Dibuja el juego. Solo lee el estado: no tiene reglas del juego.
 * Para no afectar el rendimiento (HU-11 / T07) solo usa figuras simples, sin imágenes.
 */
@Composable
fun GameCanvas(state: GameState, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        drawRect(SpaceBackground)
        state.stars.forEach { drawStar(it) }                       // HU-11 / T01
        if (!state.isReady || state.status == GameStatus.MENU) return@Canvas

        val t = state.elapsedTime
        state.powerUps.forEach { drawPowerUp(it, t) }
        state.enemies.forEach { drawEnemy(it) }
        state.boss?.let { drawBoss(it, t) }
        state.bullets.forEach { drawBullet(it) }                   // HU-11 / T02
        state.enemyBullets.forEach { drawEnemyBullet(it) }
        if (state.status != GameStatus.GAME_OVER) drawPlayer(state, t)
        state.explosions.forEach { drawExplosion(it) }             // HU-11 / T03
    }
}

private fun DrawScope.drawStar(star: Star) {
    drawCircle(Color.White.copy(alpha = 0.25f + star.radius / 5f), star.radius, Offset(star.x, star.y))
}

private fun DrawScope.drawPlayer(state: GameState, t: Float) {
    val p = state.player
    // Parpadea mientras es invulnerable (HU-04 / T04).
    val alpha = if (state.isInvulnerable && (t * 10).toInt() % 2 == 0) 0.3f else 1f

    // Llama del motor que cambia de tamaño.
    val flame = p.height * (0.25f + 0.1f * sin(t * 40f))
    val flamePath = Path().apply {
        moveTo(p.centerX - p.width * 0.15f, p.y + p.height)
        lineTo(p.centerX + p.width * 0.15f, p.y + p.height)
        lineTo(p.centerX, p.y + p.height + flame)
        close()
    }
    drawPath(flamePath, FlameColor.copy(alpha = alpha))

    val ship = Path().apply {
        moveTo(p.centerX, p.y)
        lineTo(p.x + p.width, p.y + p.height)
        lineTo(p.centerX, p.y + p.height * 0.8f)
        lineTo(p.x, p.y + p.height)
        close()
    }
    drawPath(ship, PlayerColor.copy(alpha = alpha))
    drawCircle(Color.White.copy(alpha = alpha), p.width * 0.08f, Offset(p.centerX, p.y + p.height * 0.45f))

    if (state.hasPowerUp(PowerUpType.SHIELD)) {
        drawCircle(
            color = powerUpColor(PowerUpType.SHIELD).copy(alpha = 0.6f + 0.2f * sin(t * 6f)),
            radius = p.width * 0.8f,
            center = Offset(p.centerX, p.centerY),
            style = Stroke(width = p.width * 0.06f),
        )
    }
}

private fun DrawScope.drawEnemy(e: Enemy) {
    val color = if (e.hitFlash > 0f) Color.White else enemyColor(e.type)
    val topLeft = Offset(e.x, e.y)
    val size = Size(e.width, e.height)
    when (e.type) {
        EnemyType.BASIC -> drawRoundRect(color, topLeft, size, CornerRadius(e.width * 0.15f))
        EnemyType.FAST -> drawPath(Path().apply {
            moveTo(e.centerX, e.y); lineTo(e.x + e.width, e.centerY)
            lineTo(e.centerX, e.y + e.height); lineTo(e.x, e.centerY); close()
        }, color)
        EnemyType.TANK -> {
            drawRect(color, topLeft, size)
            drawRect(Color.Black.copy(alpha = 0.3f), Offset(e.x + e.width * 0.2f, e.y + e.height * 0.2f), Size(e.width * 0.6f, e.height * 0.6f))
        }
        EnemyType.ZIGZAG -> drawOval(color, topLeft, size)
        EnemyType.DIAGONAL -> drawPath(Path().apply {
            moveTo(e.x, e.y); lineTo(e.x + e.width, e.y); lineTo(e.centerX, e.y + e.height); close()
        }, color)
        EnemyType.CHASER -> {
            drawCircle(color, e.width / 2f, Offset(e.centerX, e.centerY))
            drawCircle(Color.Black, e.width * 0.18f, Offset(e.centerX, e.centerY + e.height * 0.1f))
        }
    }
    // Barra de vida para los enemigos que resisten varios impactos (HU-06 / T07).
    if (e.maxHealth > 1) {
        val barHeight = e.height * 0.08f
        val barY = e.y - barHeight * 2f
        drawRect(Color.DarkGray, Offset(e.x, barY), Size(e.width, barHeight))
        drawRect(Color(0xFF76FF03), Offset(e.x, barY), Size(e.width * e.health / e.maxHealth, barHeight))
    }
}

private fun DrawScope.drawBoss(b: Boss, t: Float) {
    val body = if (b.hitFlash > 0f) Color.White else BossColor
    // Alas
    drawPath(Path().apply {
        moveTo(b.x, b.y + b.height * 0.3f); lineTo(b.x + b.width, b.y + b.height * 0.3f)
        lineTo(b.x + b.width * 0.85f, b.y + b.height * 0.8f); lineTo(b.x + b.width * 0.15f, b.y + b.height * 0.8f); close()
    }, BossDetail)
    // Cuerpo
    drawRoundRect(body, Offset(b.x + b.width * 0.2f, b.y), Size(b.width * 0.6f, b.height), CornerRadius(b.height * 0.25f))
    // Ojos según la fase: más rojos cuanto más enojado está.
    val eye = when (b.phase) { 1 -> Color(0xFFFFEB3B); 2 -> Color(0xFFFF9800); else -> Color(0xFFFF1744) }
    drawCircle(eye, b.height * 0.08f, Offset(b.x + b.width * 0.4f, b.y + b.height * 0.3f))
    drawCircle(eye, b.height * 0.08f, Offset(b.x + b.width * 0.6f, b.y + b.height * 0.3f))
    // Punto débil que brilla (HU-09 / T06).
    val wp = b.weakPoint
    val glow = 0.5f + 0.5f * sin(t * 8f)
    drawCircle(Color(0xFFFF1744).copy(alpha = 0.3f * glow), wp.width * 0.9f, Offset(wp.centerX, wp.centerY))
    drawCircle(Color(0xFFFF5252), wp.width * 0.45f, Offset(wp.centerX, wp.centerY))
}

private fun DrawScope.drawBullet(b: Bullet) {
    // Resplandor detrás del proyectil.
    drawRoundRect(BulletColor.copy(alpha = 0.25f), Offset(b.x - b.width, b.y - b.width), Size(b.width * 3f, b.height + b.width * 2f), CornerRadius(b.width * 1.5f))
    drawRoundRect(BulletColor, Offset(b.x, b.y), Size(b.width, b.height), CornerRadius(b.width / 2f))
}

private fun DrawScope.drawEnemyBullet(b: EnemyBullet) {
    val center = Offset(b.x + b.width / 2f, b.y + b.height / 2f)
    drawCircle(EnemyBulletColor.copy(alpha = 0.3f), b.width, center)
    drawCircle(EnemyBulletColor, b.width / 2f, center)
}

private fun DrawScope.drawPowerUp(p: PowerUp, t: Float) {
    val color = powerUpColor(p.type)
    val center = Offset(p.x + p.size / 2f, p.y + p.size / 2f)
    val r = p.size / 2f
    drawCircle(color.copy(alpha = 0.25f + 0.15f * sin(t * 6f)), r * 1.3f, center)
    drawCircle(color, r, center, style = Stroke(width = r * 0.18f))
    when (p.type) {
        PowerUpType.SHIELD -> drawCircle(color, r * 0.45f, center, style = Stroke(width = r * 0.15f))
        PowerUpType.TRIPLE_SHOT -> listOf(-0.4f, 0f, 0.4f).forEach {
            drawCircle(color, r * 0.15f, Offset(center.x + r * it, center.y))
        }
        PowerUpType.RAPID_FIRE -> drawPath(Path().apply {
            moveTo(center.x, center.y - r * 0.5f); lineTo(center.x + r * 0.4f, center.y + r * 0.4f)
            lineTo(center.x - r * 0.4f, center.y + r * 0.4f); close()
        }, color)
        PowerUpType.EXTRA_LIFE -> {
            drawRect(color, Offset(center.x - r * 0.12f, center.y - r * 0.5f), Size(r * 0.24f, r))
            drawRect(color, Offset(center.x - r * 0.5f, center.y - r * 0.12f), Size(r, r * 0.24f))
        }
    }
}

private fun DrawScope.drawExplosion(e: Explosion) {
    val p = e.progress
    val center = Offset(e.centerX, e.centerY)
    drawCircle(Color(0xFFFF6D00).copy(alpha = 1f - p), e.maxRadius * (0.3f + 0.7f * p), center)
    drawCircle(Color(0xFFFFEB3B).copy(alpha = (1f - p) * 0.9f), e.maxRadius * 0.5f * (1f - p * 0.5f), center)
    drawCircle(Color.White.copy(alpha = (1f - p) * 0.6f), e.maxRadius * (0.3f + 0.9f * p), center, style = Stroke(width = 3f))
}
