package com.example.spaceshooter.model

/**
 * Cosas que pasaron en un cuadro y que la interfaz necesita saber
 * (para reproducir sonidos o guardar el resultado), sin que GameManager
 * dependa de Android.
 */
enum class GameEvent {
    SHOT, ENEMY_HIT, ENEMY_DESTROYED, PLAYER_HIT, SHIELD_BLOCKED, POWER_UP,
    BOSS_WARNING, BOSS_HIT, BOSS_DEFEATED, LEVEL_UP, GAME_OVER, VICTORY,
}
