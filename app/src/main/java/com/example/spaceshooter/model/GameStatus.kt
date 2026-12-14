package com.example.spaceshooter.model

/** Estados posibles de una partida. Por ahora solo se usa PLAYING; HU-04 usará el resto. */
enum class GameStatus { MENU, PLAYING, PAUSED, GAME_OVER, VICTORY }
