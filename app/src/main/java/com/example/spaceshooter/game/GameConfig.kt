package com.example.spaceshooter.game

/**
 * Parámetros ajustables del juego en un solo lugar.
 * Tamaños y velocidades son proporciones de la pantalla, para que el juego
 * se comporte igual en cualquier resolución. Los tiempos están en segundos.
 */
data class GameConfig(
    // Nave
    val playerWidthRatio: Float = 0.12f,
    val playerBottomMarginRatio: Float = 0.17f,
    val playerMinYRatio: Float = 0.5f,
    val playerHitboxShrink: Float = 0.2f,      // la nave es un triángulo: su área real es menor

    // Proyectiles (HU-02)
    val bulletWidthRatio: Float = 0.015f,
    val bulletHeightRatio: Float = 0.04f,
    val defaultBulletSpeedRatio: Float = 0.9f,
    val minBulletSpeedRatio: Float = 0.4f,
    val maxBulletSpeedRatio: Float = 2.0f,
    val fireCooldown: Float = 0.25f,
    val rapidFireCooldown: Float = 0.12f,      // HU-08
    val tripleShotSpreadRatio: Float = 0.25f,  // vx = speed * ratio
    val autoFireInterval: Float = 0.35f,
    val maxBullets: Int = 30,

    // Vidas y estados (HU-04)
    val initialLives: Int = 3,
    val maxLives: Int = 5,
    val invulnerabilityDuration: Float = 1.5f,
    val shieldBlockInvulnerability: Float = 0.5f,

    // Jefe (HU-09)
    val bossWarningDuration: Float = 2.5f,
    val bossWidthRatio: Float = 0.45f,
    val bossTopRatio: Float = 0.08f,
    val bossBulletSizeRatio: Float = 0.022f,
    val bossBulletSpeedRatio: Float = 0.4f,
    val weakPointMultiplier: Int = 2,

    // Power-ups (HU-08)
    val powerUpDropChance: Float = 0.12f,
    val powerUpSizeRatio: Float = 0.07f,
    val powerUpSpeedRatio: Float = 0.18f,

    // Efectos (HU-11)
    val explosionDuration: Float = 0.45f,
    val starCount: Int = 70,
    val levelBannerDuration: Float = 2f,

    val maxDeltaTime: Float = 0.05f,
)
