package com.example.spaceshooter.controller

import com.example.spaceshooter.model.Boss
import com.example.spaceshooter.model.Box
import com.example.spaceshooter.model.Bullet
import com.example.spaceshooter.model.Enemy
import com.example.spaceshooter.model.EnemyBullet
import com.example.spaceshooter.model.PowerUp

/**
 * Detección de colisiones (HU-03 / T02).
 * Solo calcula: no cambia vidas ni puntos. GameManager decide qué hacer con el resultado.
 */
class CollisionController {

    /** Intersección de rectángulos, AABB (T03). Tocarse solo en el borde no cuenta. */
    fun intersects(a: Box, b: Box): Boolean =
        a.left < b.right && a.right > b.left && a.top < b.bottom && a.bottom > b.top

    /** Resultado de cruzar proyectiles con enemigos. */
    data class BulletEnemyResult(
        val bullets: List<Bullet>,        // con active = false los que impactaron
        val enemies: List<Enemy>,         // enemigos que siguen vivos (con su vida actualizada)
        val destroyed: List<Enemy>,       // enemigos destruidos en este cuadro
        val hits: Int,                    // impactos que no destruyeron
    )

    /**
     * T04–T06: cada proyectil impacta como máximo a un enemigo y queda inactivo,
     * así un mismo proyectil no genera impactos repetidos.
     * Un enemigo solo se destruye cuando su vida llega a 0 (resistencia, HU-06 / T07).
     */
    fun resolveBulletsVsEnemies(bullets: List<Bullet>, enemies: List<Enemy>): BulletEnemyResult {
        val alive = enemies.toMutableList()
        val destroyed = mutableListOf<Enemy>()
        var hits = 0
        val updatedBullets = bullets.map { bullet ->
            if (!bullet.active) return@map bullet
            val index = alive.indexOfFirst { intersects(bullet.bounds, it.bounds) }
            if (index < 0) return@map bullet

            val damaged = alive[index].let { it.copy(health = it.health - bullet.damage, hitFlash = 0.1f) }
            if (damaged.isDestroyed) {
                alive.removeAt(index)
                destroyed += damaged
            } else {
                alive[index] = damaged
                hits++
            }
            bullet.copy(active = false)
        }
        return BulletEnemyResult(updatedBullets, alive, destroyed, hits)
    }

    /** Resultado de cruzar proyectiles con el jefe. */
    data class BulletBossResult(val bullets: List<Bullet>, val boss: Boss, val hits: Int)

    /** Daño al jefe; el punto débil multiplica el daño (HU-09 / T06). Mientras entra es inmune. */
    fun resolveBulletsVsBoss(bullets: List<Bullet>, boss: Boss, weakPointMultiplier: Int): BulletBossResult {
        if (boss.entering) return BulletBossResult(bullets, boss, 0)
        var health = boss.health
        var hits = 0
        val updated = bullets.map { bullet ->
            if (!bullet.active || health <= 0) return@map bullet
            val damage = when {
                intersects(bullet.bounds, boss.weakPoint) -> bullet.damage * weakPointMultiplier
                intersects(bullet.bounds, boss.bounds) -> bullet.damage
                else -> return@map bullet
            }
            health -= damage
            hits++
            bullet.copy(active = false)
        }
        val newBoss = if (hits > 0) boss.copy(health = health.coerceAtLeast(0), hitFlash = 0.08f) else boss
        return BulletBossResult(updated, newBoss, hits)
    }

    /** T07: primer enemigo que toca la nave, o null. */
    fun enemyHittingPlayer(enemies: List<Enemy>, playerHitbox: Box): Enemy? =
        enemies.firstOrNull { intersects(it.bounds, playerHitbox) }

    fun enemyBulletsHittingPlayer(bullets: List<EnemyBullet>, playerHitbox: Box): List<EnemyBullet> =
        bullets.filter { intersects(it.bounds, playerHitbox) }

    fun bossTouchesPlayer(boss: Boss, playerHitbox: Box): Boolean = intersects(boss.bounds, playerHitbox)

    fun powerUpsCollected(powerUps: List<PowerUp>, playerBox: Box): List<PowerUp> =
        powerUps.filter { intersects(it.bounds, playerBox) }
}
