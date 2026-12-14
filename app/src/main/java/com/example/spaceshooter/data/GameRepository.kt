package com.example.spaceshooter.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.spaceshooter.model.GameRecord
import com.example.spaceshooter.model.Settings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "space_shooter")

/**
 * Almacenamiento local con DataStore (HU-12 / T03).
 *
 * Se eligió DataStore Preferences y no Room porque los datos son pocos y simples
 * (un historial corto y tres preferencias): no hacen falta tablas ni consultas.
 * Los datos sobreviven al cerrar y abrir la app (T08).
 */
class GameRepository(context: Context) {

    private val store = context.applicationContext.dataStore

    /** Si el archivo no se puede leer, se continúa con valores vacíos en vez de cerrar la app. */
    private val data: Flow<Preferences> = store.data.catch { error ->
        if (error is IOException) emit(emptyPreferences()) else throw error
    }

    /** Historial de partidas (T05). */
    val records: Flow<List<GameRecord>> = data.map { GameRecordCodec.decode(it[RECORDS]) }

    val settings: Flow<Settings> = data.map {
        Settings(
            musicEnabled = it[MUSIC] ?: true,
            soundEnabled = it[SOUND] ?: true,
            bulletSpeedRatio = it[BULLET_SPEED] ?: Settings().bulletSpeedRatio,
        )
    }

    /** Guarda el resultado al terminar una partida (T04). Se conservan las últimas MAX_RECORDS. */
    suspend fun saveRecord(record: GameRecord) {
        store.edit { prefs ->
            val all = GameRecordCodec.decode(prefs[RECORDS]) + record
            prefs[RECORDS] = GameRecordCodec.encode(all.takeLast(MAX_RECORDS))
        }
    }

    suspend fun clearRecords() {
        store.edit { it.remove(RECORDS) }
    }

    suspend fun setMusicEnabled(enabled: Boolean) {
        store.edit { it[MUSIC] = enabled }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        store.edit { it[SOUND] = enabled }
    }

    suspend fun setBulletSpeed(ratio: Float) {
        store.edit { it[BULLET_SPEED] = ratio }
    }

    private companion object {
        const val MAX_RECORDS = 100
        val RECORDS = stringPreferencesKey("records")
        val MUSIC = booleanPreferencesKey("music_enabled")
        val SOUND = booleanPreferencesKey("sound_enabled")
        val BULLET_SPEED = floatPreferencesKey("bullet_speed")
    }
}
