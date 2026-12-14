package com.example.spaceshooter.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import com.example.spaceshooter.model.GameStatus
import com.example.spaceshooter.ui.game.GameCanvas
import com.example.spaceshooter.ui.game.GameScreen
import com.example.spaceshooter.ui.screens.InstructionsScreen
import com.example.spaceshooter.ui.screens.MenuScreen
import com.example.spaceshooter.ui.screens.RecordsScreen
import com.example.spaceshooter.ui.screens.SettingsScreen

/**
 * Raíz de la interfaz. El lienzo con el fondo animado está siempre detrás y
 * encima se muestra la pantalla actual (menú, partida, récords…).
 */
@Composable
fun SpaceShooterApp(viewModel: GameViewModel) {
    val manager = viewModel.gameManager
    val state = manager.state

    // Bucle del juego: una vez por cuadro de pantalla.
    LaunchedEffect(viewModel) {
        var lastFrame = 0L
        while (true) {
            withFrameNanos { now ->
                if (lastFrame != 0L) viewModel.onFrame((now - lastFrame) / 1_000_000_000f)
                lastFrame = now
            }
        }
    }

    // Botón "atrás" del teléfono: pausa la partida o vuelve al menú.
    BackHandler(enabled = viewModel.screen != Screen.MENU) {
        if (viewModel.screen == Screen.GAME && state.status == GameStatus.PLAYING) viewModel.pauseGame()
        else if (viewModel.screen == Screen.GAME) viewModel.exitToMenu()
        else viewModel.navigate(Screen.MENU)
    }

    Box(Modifier.fillMaxSize()) {
        GameCanvas(
            state = state,
            modifier = Modifier
                .fillMaxSize()
                .onSizeChanged { manager.onAreaSizeChanged(it.width.toFloat(), it.height.toFloat()) },
        )

        when (viewModel.screen) {
            Screen.MENU -> MenuScreen(
                bestScore = state.score.best,
                onPlay = viewModel::startGame,
                onInstructions = { viewModel.navigate(Screen.INSTRUCTIONS) },
                onRecords = { viewModel.navigate(Screen.RECORDS) },
                onSettings = { viewModel.navigate(Screen.SETTINGS) },
            )
            Screen.GAME -> GameScreen(viewModel)
            Screen.INSTRUCTIONS -> InstructionsScreen(onBack = { viewModel.navigate(Screen.MENU) })
            Screen.SETTINGS -> {
                val settings by viewModel.settings.collectAsState()
                SettingsScreen(
                    settings = settings,
                    speedRange = manager.config.minBulletSpeedRatio..manager.config.maxBulletSpeedRatio,
                    onMusicChange = { viewModel.setMusicEnabled(it) },
                    onSoundChange = { viewModel.setSoundEnabled(it) },
                    onBulletSpeedChange = { viewModel.setBulletSpeed(it) },
                    onBack = { viewModel.navigate(Screen.MENU) },
                )
            }
            Screen.RECORDS -> {
                val records by viewModel.records.collectAsState()
                RecordsScreen(records = records, onBack = { viewModel.navigate(Screen.MENU) })
            }
        }
    }
}
