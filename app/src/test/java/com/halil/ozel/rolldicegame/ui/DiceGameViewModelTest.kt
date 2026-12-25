package com.halil.ozel.rolldicegame.ui

import com.halil.ozel.rolldicegame.data.GameStore
import com.halil.ozel.rolldicegame.game.DiceGameState
import com.halil.ozel.rolldicegame.game.DiceRoll
import com.halil.ozel.rolldicegame.game.DiceRoller
import com.halil.ozel.rolldicegame.game.UpgradeId
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DiceGameViewModelTest {
    private val store = JsonStore()
    private val roller = DiceRoller { DiceRoll(6, 6) }

    @Test
    fun theGameGoesOnAfterARestart() {
        val first = DiceGameViewModel(store, diceRoller = roller)
        repeat(3) { first.accept(DiceGameIntent.RollClicked) }

        val second = DiceGameViewModel(store, diceRoller = roller)
        assertEquals(first.uiState.value, second.uiState.value)
        assertTrue(second.uiState.value.coins > 0)
    }

    @Test
    fun startingOverClearsTheSavedGame() {
        val viewModel = DiceGameViewModel(store, diceRoller = roller)
        viewModel.accept(DiceGameIntent.RollClicked)
        viewModel.accept(DiceGameIntent.ResetClicked)

        assertEquals(0, DiceGameViewModel(store).uiState.value.coins)
        assertTrue(DiceGameViewModel(store).uiState.value.history.isEmpty())
    }

    @Test
    fun aPowerIsNotSoldWithoutEnoughCoins() {
        val viewModel = DiceGameViewModel(store)
        viewModel.accept(DiceGameIntent.UpgradeClicked(UpgradeId.DOUBLE_BOOST))

        assertTrue(viewModel.uiState.value.ownedUpgrades.isEmpty())
        assertEquals("Need 130 more coins for Doubles Boost.", viewModel.uiState.value.lastMessage)
    }

    /** Goes through JSON like the real store. */
    private class JsonStore : GameStore {
        private var json: String? = null
        override fun load() = json?.let { Json.decodeFromString<DiceGameState>(it) }
        override fun save(state: DiceGameState) { json = Json.encodeToString(state) }
    }
}
