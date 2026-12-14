package com.example.spaceshooter.controller

import com.example.spaceshooter.game.GameConfig
import com.example.spaceshooter.model.Bullet
import com.example.spaceshooter.model.Player

/** Crea, mueve y descarta proyectiles, y decide si se permite un disparo (HU-02 / T02). */
class BulletController(private val config: GameConfig) {

    /**
     * Proyectiles centrados sobre la punta de la nave.
     * @param triple true con el power-up de disparo triple (HU-08): tres proyectiles en abanico.
     * @param nextId genera un id único por proyectil.
     */
    fun create(
        player: Player,
        areaWidth: Float,
        areaHeight: Float,
        speedRatio: Float,
        triple: Boolean = false,
        nextId: () -> Long,
    ): List<Bullet> {
        val width = areaWidth * config.bulletWidthRatio
        val height = areaHeight * config.bulletHeightRatio
        val speed = areaHeight * speedRatio
        val directions = if (triple) listOf(-1f, 0f, 1f) else listOf(0f)
        return directions.map { dir ->
            Bullet(
                id = nextId(),
                x = player.centerX - width / 2f,
                y = player.y - height,
                width = width,
                height = height,
                speed = speed,
                vx = dir * speed * config.tripleShotSpreadRatio,
            )
        }
    }

    /** Sube el proyectil (en pantalla Y disminuye hacia arriba) y lo desplaza en X si va en abanico. */
    fun move(bullet: Bullet, dt: Float): Bullet =
        bullet.copy(x = bullet.x + bullet.vx * dt, y = bullet.y - bullet.speed * dt)

    /** Fuera del área cuando sale por arriba o por los lados (T08). */
    fun isOutOfArea(bullet: Bullet, areaWidth: Float): Boolean =
        bullet.y + bullet.height < 0f || bullet.x + bullet.width < 0f || bullet.x > areaWidth

    /** Control de frecuencia (T09): tiempo mínimo entre disparos y tope de proyectiles. */
    fun canShoot(now: Float, lastShotAt: Float, activeBullets: Int, cooldown: Float = config.fireCooldown): Boolean =
        now - lastShotAt >= cooldown && activeBullets < config.maxBullets
}
