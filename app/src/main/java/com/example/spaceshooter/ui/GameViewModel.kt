package com.example.spaceshooter.ui

import androidx.lifecycle.ViewModel
import com.example.spaceshooter.game.GameManager

/**
 * Mantiene vivo el GameManager mientras la Activity se recrea
 * (por ejemplo al cambiar el tema del sistema), para no perder la partida.
 */
class GameViewModel : ViewModel() {
    val gameManager = GameManager()
}
