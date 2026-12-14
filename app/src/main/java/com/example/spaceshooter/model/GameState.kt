package com.example.spaceshooter.model

/**
 * Toda la información de una partida en un solo objeto inmutable (HU-01 / T03).
 *
 * Es inmutable a propósito: cada cambio crea una copia nueva con copy().
 * GameManager guarda esa copia en un mutableStateOf, así Compose detecta
 * el cambio y vuelve a dibujar la pantalla (HU-01 / T06).
 *
 * @param areaWidth  ancho del área de juego en píxeles (0 hasta que se mide la pantalla).
 * @param areaHeight alto del área de juego en píxeles.
 * @param bulletSpeedRatio velocidad de los proyectiles como fracción del alto de pantalla por segundo.
 * @param shotsFired total de disparos realizados en la partida.
 */
data class GameState(
    val areaWidth: Float = 0f,
    val areaHeight: Float = 0f,
    val player: Player = Player(),
    val enemies: List<Enemy> = emptyList(),
    val bullets: List<Bullet> = emptyList(),
    val score: Int = 0,
    val lives: Int = 3,
    val status: GameStatus = GameStatus.PLAYING,
    val autoFire: Boolean = false,
    val bulletSpeedRatio: Float = 0.9f,
    val shotsFired: Int = 0,
) {
    /** El juego solo puede avanzar cuando ya se conoce el tamaño de la pantalla. */
    val isReady: Boolean get() = areaWidth > 0f && areaHeight > 0f
}
