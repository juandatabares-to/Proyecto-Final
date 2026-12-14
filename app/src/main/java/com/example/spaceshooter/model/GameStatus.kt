package com.example.spaceshooter.model

/** Estados de una partida (HU-04 / T01). */
enum class GameStatus { MENU, PLAYING, PAUSED, GAME_OVER, VICTORY }

/** Momento del nivel actual (HU-07, HU-09). */
enum class LevelPhase { WAVES, BOSS_WARNING, BOSS }
