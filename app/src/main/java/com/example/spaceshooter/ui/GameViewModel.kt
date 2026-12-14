package com.example.spaceshooter.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceshooter.audio.SoundManager
import com.example.spaceshooter.data.GameRepository
import com.example.spaceshooter.game.GameManager
import com.example.spaceshooter.model.GameEvent
import com.example.spaceshooter.model.GameRecord
import com.example.spaceshooter.model.Settings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Pantallas de la app (HU-10 / T02). */
enum class Screen { MENU, GAME, INSTRUCTIONS, SETTINGS, RECORDS }

/**
 * Une la lógica del juego (GameManager) con Android: audio, almacenamiento y navegación.
 * Sobrevive a la recreación de la Activity, así la partida no se pierde.
 */
class GameViewModel(application: Application) : AndroidViewModel(application) {

    val gameManager = GameManager()
    private val repository = GameRepository(application)
    private val sound = SoundManager(application)
    private var inForeground = false

    var screen by mutableStateOf(Screen.MENU)
        private set

    val records: StateFlow<List<GameRecord>> =
        repository.records.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val settings: StateFlow<Settings> =
        repository.settings.stateIn(viewModelScope, SharingStarted.Eagerly, Settings())

    init {
        // El récord guardado se muestra desde el inicio (HU-05 / T06).
        viewModelScope.launch {
            repository.records.collect { list -> gameManager.setBestScore(list.maxOfOrNull { it.score } ?: 0) }
        }
        // Aplicar las preferencias guardadas.
        viewModelScope.launch {
            repository.settings.collect { s ->
                sound.soundEnabled = s.soundEnabled
                sound.setMusicEnabled(s.musicEnabled)
                if (s.musicEnabled && inForeground) sound.startMusic()
                gameManager.setBulletSpeedRatio(s.bulletSpeedRatio)
            }
        }
    }

    /** Se llama una vez por cuadro desde la UI. */
    fun onFrame(deltaSeconds: Float) {
        gameManager.update(deltaSeconds)
        for (event in gameManager.consumeEvents()) {
            sound.play(event)
            if (event == GameEvent.GAME_OVER || event == GameEvent.VICTORY) saveResult()
        }
    }

    /** HU-05 / T05 y HU-12 / T04: guardar el resultado al terminar la partida. */
    private fun saveResult() {
        val record = gameManager.buildRecord(System.currentTimeMillis())
        viewModelScope.launch { repository.saveRecord(record) }
    }

    // Navegación y estados
    fun navigate(to: Screen) { screen = to }

    fun startGame() {
        gameManager.startGame()
        screen = Screen.GAME
    }

    fun pauseGame() = gameManager.pause()
    fun resumeGame() = gameManager.resume()

    fun exitToMenu() {
        gameManager.goToMenu()
        screen = Screen.MENU
    }

    // Configuración
    fun setMusicEnabled(enabled: Boolean) = viewModelScope.launch { repository.setMusicEnabled(enabled) }
    fun setSoundEnabled(enabled: Boolean) = viewModelScope.launch { repository.setSoundEnabled(enabled) }
    fun setBulletSpeed(ratio: Float) = viewModelScope.launch { repository.setBulletSpeed(ratio) }
    fun clearRecords() = viewModelScope.launch { repository.clearRecords() }

    // Ciclo de vida: al salir de la app se pausa la partida y la música.
    fun onAppResumed() {
        inForeground = true
        if (settings.value.musicEnabled) sound.startMusic()
    }

    fun onAppPaused() {
        inForeground = false
        gameManager.pause()
        sound.pauseMusic()
    }

    override fun onCleared() {
        sound.release()
    }
}
