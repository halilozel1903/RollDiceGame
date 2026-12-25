package com.halil.ozel.rolldicegame.ui

import com.halil.ozel.rolldicegame.game.UpgradeId

sealed interface DiceGameIntent {
    data object RollClicked : DiceGameIntent
    data class UpgradeClicked(val upgradeId: UpgradeId) : DiceGameIntent
    data object ExtraRollClicked : DiceGameIntent
    data object ResetClicked : DiceGameIntent
}

sealed interface DiceGameEffect {
    /** Tells the result of a purchase. The board already shows the message of a roll. */
    data class Message(val message: String) : DiceGameEffect
}
