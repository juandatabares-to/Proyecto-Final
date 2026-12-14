package com.example.spaceshooter.game

/**
 * Parámetros ajustables del juego en un solo lugar.
 *
 * Los tamaños y velocidades son proporciones de la pantalla (no píxeles fijos),
 * para que el juego se vea y se sienta igual en cualquier dispositivo
 * (criterio de HU-02: "funciona con diferentes tamaños de pantalla").
 * Los tiempos están en segundos.
 */
data class GameConfig(
    // Nave
    val playerWidthRatio: Float = 0.12f,        // fracción del ancho de pantalla
    val playerBottomMarginRatio: Float = 0.15f, // espacio libre abajo para los botones
    val playerMinYRatio: Float = 0.5f,          // la nave solo se mueve en la mitad inferior

    // Enemigos
    val enemySizeRatio: Float = 0.10f,          // fracción del ancho
    val enemySpeedRatio: Float = 0.25f,         // fracción del alto por segundo
    val enemySpawnInterval: Float = 1.0f,

    // Proyectiles (HU-02)
    val bulletWidthRatio: Float = 0.015f,       // fracción del ancho
    val bulletHeightRatio: Float = 0.04f,       // fracción del alto
    val defaultBulletSpeedRatio: Float = 0.9f,  // fracción del alto por segundo
    val minBulletSpeedRatio: Float = 0.4f,
    val maxBulletSpeedRatio: Float = 2.0f,
    val fireCooldown: Float = 0.25f,            // mínimo entre disparos → máx. 4 por segundo
    val autoFireInterval: Float = 0.35f,
    val maxBullets: Int = 20,                   // tope de proyectiles en pantalla

    // Partida
    val initialLives: Int = 3,
    val maxDeltaTime: Float = 0.05f,            // evita saltos si un cuadro tarda mucho
)
