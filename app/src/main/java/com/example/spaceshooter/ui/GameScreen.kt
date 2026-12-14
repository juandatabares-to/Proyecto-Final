package com.example.spaceshooter.ui

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Pantalla de juego. Responsabilidades (HU-01 / T05):
 *  1. Ejecutar el bucle de cuadros y pasarle el tiempo a GameManager.
 *  2. Traducir los gestos y botones en llamadas a GameManager.
 *  3. Componer el lienzo y los controles.
 * La generación, el movimiento y los disparos viven en GameManager y sus controladores.
 */
@Composable
fun GameScreen(viewModel: GameViewModel = viewModel()) {
    val manager = viewModel.gameManager
    val state = manager.state

    // Bucle del juego: se ejecuta una vez por cuadro de pantalla.
    LaunchedEffect(manager) {
        var lastFrame = 0L
        while (true) {
            withFrameNanos { now ->
                if (lastFrame != 0L) manager.update((now - lastFrame) / 1_000_000_000f)
                lastFrame = now
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GameCanvas(
            state = state,
            modifier = Modifier
                .fillMaxSize()
                .onSizeChanged { manager.onAreaSizeChanged(it.width.toFloat(), it.height.toFloat()) }
                .pointerInput(manager) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        manager.onDrag(dragAmount.x, dragAmount.y)
                    }
                },
        )

        // Información de depuración útil como evidencia de T08 (los proyectiles se eliminan).
        Text(
            text = "Proyectiles: ${state.bullets.size}   Enemigos: ${state.enemies.size}   Disparos: ${state.shotsFired}",
            color = Color.White,
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
        )

        GameControls(
            autoFire = state.autoFire,
            onAutoFireChange = manager::setAutoFire,
            bulletSpeedRatio = state.bulletSpeedRatio,
            bulletSpeedRange = manager.config.minBulletSpeedRatio..manager.config.maxBulletSpeedRatio,
            onBulletSpeedChange = manager::setBulletSpeedRatio,
            onFire = { manager.shoot() },
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}
