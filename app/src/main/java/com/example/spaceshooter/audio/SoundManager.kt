package com.example.spaceshooter.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import com.example.spaceshooter.R
import com.example.spaceshooter.model.GameEvent

/**
 * Efectos de sonido y música (HU-11 / T04, T05, T06, T07).
 *
 * Optimización (T07):
 *  - SoundPool carga los efectos cortos una sola vez en memoria y los reproduce sin retraso.
 *  - Máximo 8 sonidos simultáneos, para no saturar el audio con muchos disparos.
 *  - La música usa un solo MediaPlayer en bucle y se pausa cuando la app pasa a segundo plano.
 */
class SoundManager(context: Context) {

    private val appContext = context.applicationContext

    private val soundPool: SoundPool = SoundPool.Builder()
        .setMaxStreams(8)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        )
        .build()

    private fun load(resId: Int): Int = soundPool.load(appContext, resId, 1)

    private val shot = load(R.raw.shot)
    private val hit = load(R.raw.hit)
    private val sounds: Map<GameEvent, Int> = mapOf(
        GameEvent.SHOT to shot,
        GameEvent.ENEMY_HIT to hit,
        GameEvent.BOSS_HIT to hit,
        GameEvent.SHIELD_BLOCKED to hit,
        GameEvent.ENEMY_DESTROYED to load(R.raw.explosion),
        GameEvent.PLAYER_HIT to load(R.raw.player_hit),
        GameEvent.POWER_UP to load(R.raw.powerup),
        GameEvent.BOSS_WARNING to load(R.raw.boss_warning),
        GameEvent.BOSS_DEFEATED to load(R.raw.boss_defeated),
        GameEvent.LEVEL_UP to load(R.raw.level_up),
        GameEvent.GAME_OVER to load(R.raw.game_over),
        GameEvent.VICTORY to load(R.raw.victory),
    )

    private var music: MediaPlayer? = null

    var soundEnabled: Boolean = true
    var musicEnabled: Boolean = true
        private set

    fun play(event: GameEvent) {
        if (!soundEnabled) return
        val id = sounds[event] ?: return
        val volume = if (id == shot || id == hit) 0.35f else 0.8f
        soundPool.play(id, volume, volume, 1, 0, 1f)
    }

    fun startMusic() {
        if (!musicEnabled) return
        if (music == null) {
            music = MediaPlayer.create(appContext, R.raw.music)?.apply {
                isLooping = true
                setVolume(0.35f, 0.35f)
            }
        }
        music?.let { if (!it.isPlaying) it.start() }
    }

    fun pauseMusic() {
        music?.let { if (it.isPlaying) it.pause() }
    }

    fun setMusicEnabled(enabled: Boolean) {
        musicEnabled = enabled
        if (!enabled) pauseMusic()
    }

    fun release() {
        soundPool.release()
        music?.release()
        music = null
    }
}
