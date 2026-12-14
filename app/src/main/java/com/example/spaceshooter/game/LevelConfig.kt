package com.example.spaceshooter.game

import com.example.spaceshooter.model.EnemyType

/**
 * Reglas de un nivel (HU-07).
 *
 * @param spawnInterval segundos entre enemigos (menor = más difícil).
 * @param speedMultiplier multiplica la velocidad de todos los enemigos.
 * @param killsForBoss enemigos que hay que destruir para que aparezca el jefe.
 * @param enemyWeights probabilidad relativa de cada tipo de enemigo (HU-06 / T09).
 * @param bossHealth vida del jefe del nivel.
 * @param bossReward puntos por derrotar al jefe (HU-09 / T08).
 */
data class LevelConfig(
    val number: Int,
    val spawnInterval: Float,
    val speedMultiplier: Float,
    val killsForBoss: Int,
    val enemyWeights: Map<EnemyType, Int>,
    val bossHealth: Int,
    val bossReward: Int,
)

/** Los niveles del juego, de menor a mayor dificultad (HU-07). */
object Levels {
    val all: List<LevelConfig> = listOf(
        LevelConfig(
            number = 1, spawnInterval = 1.1f, speedMultiplier = 1.0f, killsForBoss = 15,
            enemyWeights = mapOf(EnemyType.BASIC to 6, EnemyType.FAST to 2, EnemyType.ZIGZAG to 2),
            bossHealth = 30, bossReward = 500,
        ),
        LevelConfig(
            number = 2, spawnInterval = 0.85f, speedMultiplier = 1.2f, killsForBoss = 22,
            enemyWeights = mapOf(
                EnemyType.BASIC to 4, EnemyType.FAST to 3, EnemyType.TANK to 2,
                EnemyType.ZIGZAG to 2, EnemyType.DIAGONAL to 2, EnemyType.CHASER to 1,
            ),
            bossHealth = 50, bossReward = 1000,
        ),
        LevelConfig(
            number = 3, spawnInterval = 0.65f, speedMultiplier = 1.4f, killsForBoss = 30,
            enemyWeights = mapOf(
                EnemyType.BASIC to 2, EnemyType.FAST to 3, EnemyType.TANK to 3,
                EnemyType.ZIGZAG to 2, EnemyType.DIAGONAL to 3, EnemyType.CHASER to 3,
            ),
            bossHealth = 80, bossReward = 2000,
        ),
    )

    val count: Int get() = all.size

    fun get(number: Int): LevelConfig = all[(number - 1).coerceIn(0, all.lastIndex)]

    fun isLast(number: Int): Boolean = number >= count
}
