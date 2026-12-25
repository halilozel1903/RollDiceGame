package com.halil.ozel.rolldicegame.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.halil.ozel.rolldicegame.data.GameStore
import com.halil.ozel.rolldicegame.data.PreferencesGameStore
import com.halil.ozel.rolldicegame.game.DiceGameMutation
import com.halil.ozel.rolldicegame.game.DiceGameReducer
import com.halil.ozel.rolldicegame.game.DiceGameState
import com.halil.ozel.rolldicegame.game.DiceRoller
import com.halil.ozel.rolldicegame.game.RandomDiceRoller
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.updateAndGet

class DiceGameViewModel(
    private val store: GameStore,
    private val reducer: DiceGameReducer = DiceGameReducer(),
    private val diceRoller: DiceRoller = RandomDiceRoller,
) : ViewModel() {
    private val _uiState = MutableStateFlow(store.load() ?: reducer.initialState())
    val uiState: StateFlow<DiceGameState> = _uiState.asStateFlow()

    private val _effects = MutableSharedFlow<DiceGameEffect>(extraBufferCapacity = 1)
    val effects: SharedFlow<DiceGameEffect> = _effects.asSharedFlow()

    fun accept(intent: DiceGameIntent) {
        when (intent) {
            DiceGameIntent.RollClicked -> dispatch(DiceGameMutation.RollResolved(diceRoller.roll()))
            DiceGameIntent.ExtraRollClicked -> dispatch(DiceGameMutation.ExtraRollRequested)
            DiceGameIntent.ResetClicked -> dispatch(DiceGameMutation.NewGameRequested)
            is DiceGameIntent.UpgradeClicked -> dispatch(DiceGameMutation.UpgradeRequested(intent.upgradeId))
        }
    }

    private fun dispatch(mutation: DiceGameMutation) {
        val state = _uiState.updateAndGet { reducer.reduce(it, mutation) }
        store.save(state)
        if (mutation is DiceGameMutation.UpgradeRequested) {
            _effects.tryEmit(DiceGameEffect.Message(state.lastMessage))
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = checkNotNull(this[APPLICATION_KEY])
                DiceGameViewModel(PreferencesGameStore(application.getSharedPreferences("game", Context.MODE_PRIVATE)))
            }
        }
    }
}
