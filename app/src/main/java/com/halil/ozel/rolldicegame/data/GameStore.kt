package com.halil.ozel.rolldicegame.data

import android.content.SharedPreferences
import androidx.core.content.edit
import com.halil.ozel.rolldicegame.game.DiceGameState
import kotlinx.serialization.json.Json

/** Keeps the game when the app is closed. */
interface GameStore {
    /** The saved game, or null for a new player. */
    fun load(): DiceGameState?
    fun save(state: DiceGameState)
}

class PreferencesGameStore(private val preferences: SharedPreferences) : GameStore {

    override fun load(): DiceGameState? {
        val json = preferences.getString(KEY, null) ?: return null
        // A save from a version with other rules is not worth a crash.
        return runCatching { format.decodeFromString<DiceGameState>(json) }.getOrNull()
    }

    override fun save(state: DiceGameState) = preferences.edit { putString(KEY, format.encodeToString(state)) }

    private companion object {
        const val KEY = "game"
        val format = Json { ignoreUnknownKeys = true }
    }
}
