package com.example.spaceshooter.ui.game

import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import com.example.spaceshooter.model.GameStatus
import com.example.spaceshooter.ui.GameViewModel

/**
 * Pantalla de partida: capa de controles e información sobre el lienzo.
 * El lienzo (GameCanvas) se dibuja detrás, en SpaceShooterApp.
 */
@Composable
fun GameScreen(viewModel: GameViewModel) {
    val manager = viewModel.gameManager
    val state = manager.state

    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(manager) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    manager.onDrag(dragAmount.x, dragAmount.y)
                }
            },
    ) {
        if (state.status == GameStatus.PLAYING && state.bannerTime > 0f) LevelBanner(state)

        Hud(state, onPause = viewModel::pauseGame, modifier = Modifier.align(Alignment.TopCenter))

        if (state.status == GameStatus.PLAYING) {
            GameControls(
                autoFire = state.autoFire,
                onAutoFireChange = manager::setAutoFire,
                onFire = { manager.shoot() },
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }

        when (state.status) {
            GameStatus.PAUSED -> PauseOverlay(viewModel::resumeGame, viewModel::startGame, viewModel::exitToMenu)
            GameStatus.GAME_OVER -> ResultOverlay(state, victory = false, viewModel::startGame, viewModel::exitToMenu)
            GameStatus.VICTORY -> ResultOverlay(state, victory = true, viewModel::startGame, viewModel::exitToMenu)
            else -> Unit
        }
    }
}
