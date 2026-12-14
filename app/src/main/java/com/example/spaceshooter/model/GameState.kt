package com.example.spaceshooter.model

/**
 * Toda la información de una partida en un solo objeto inmutable (HU-01 / T03).
 * Cada cambio crea una copia con copy(); GameManager la guarda en un
 * mutableStateOf para que Compose redibuje (HU-01 / T06).
 */
data class GameState(
    val areaWidth: Float = 0f,
    val areaHeight: Float = 0f,
    val status: GameStatus = GameStatus.MENU,

    // Objetos en pantalla
    val player: Player = Player(),
    val enemies: List<Enemy> = emptyList(),
    val bullets: List<Bullet> = emptyList(),
    val enemyBullets: List<EnemyBullet> = emptyList(),
    val powerUps: List<PowerUp> = emptyList(),
    val explosions: List<Explosion> = emptyList(),
    val stars: List<Star> = emptyList(),
    val boss: Boss? = null,

    // Progreso
    val score: Score = Score(),
    val lives: Int = 3,
    val invulnerableTime: Float = 0f,        // HU-04 / T04
    val level: Int = 1,                      // HU-07
    val levelPhase: LevelPhase = LevelPhase.WAVES,
    val killsThisLevel: Int = 0,
    val enemiesDestroyed: Int = 0,
    val activePowerUps: Map<PowerUpType, Float> = emptyMap(),  // tipo → segundos restantes
    val elapsedTime: Float = 0f,
    val bannerTime: Float = 0f,              // segundos que se muestra el aviso de nivel/jefe

    // Disparo
    val autoFire: Boolean = false,
    val bulletSpeedRatio: Float = 0.9f,
    val shotsFired: Int = 0,
) {
    val isReady: Boolean get() = areaWidth > 0f && areaHeight > 0f
    val isInvulnerable: Boolean get() = invulnerableTime > 0f
    fun hasPowerUp(type: PowerUpType): Boolean = activePowerUps.containsKey(type)
}
