package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.model.Bullet
import com.example.spaceshooter.model.Player

/** Crea, mueve y descarta proyectiles, y decide si se permite un disparo (HU-02 / T02). */
class BulletController(private val config: GameConfig) {

    /** Proyectil centrado sobre la punta de la nave. speedRatio = fracción del alto por segundo. */
    fun create(id: Long, player: Player, areaWidth: Float, areaHeight: Float, speedRatio: Float): Bullet {
        val width = areaWidth * config.bulletWidthRatio
        val height = areaHeight * config.bulletHeightRatio
        return Bullet(
            id = id,
            x = player.centerX - width / 2f,
            y = player.y - height,
            width = width,
            height = height,
            speed = areaHeight * speedRatio,
        )
    }

    /** Sube el proyectil: en pantalla, Y disminuye hacia arriba. */
    fun move(bullet: Bullet, dt: Float): Bullet = bullet.copy(y = bullet.y - bullet.speed * dt)

    /** Fuera del área cuando su borde inferior ya pasó el borde superior de la pantalla (T08). */
    fun isOutOfArea(bullet: Bullet): Boolean = bullet.y + bullet.height < 0f

    /**
     * Control de frecuencia (T09): solo se dispara si pasó el tiempo mínimo
     * desde el último disparo y no se alcanzó el máximo de proyectiles en pantalla.
     */
    fun canShoot(now: Float, lastShotAt: Float, activeBullets: Int): Boolean =
        now - lastShotAt >= config.fireCooldown && activeBullets < config.maxBullets
}
