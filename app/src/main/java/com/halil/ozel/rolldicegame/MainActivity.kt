package com.halil.ozel.rolldicegame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.halil.ozel.rolldicegame.game.DefaultDiceGameCatalog
import com.halil.ozel.rolldicegame.ui.DiceGameEffect
import com.halil.ozel.rolldicegame.ui.DiceGameViewModel
import com.halil.ozel.rolldicegame.ui.DiceQuestApp
import com.halil.ozel.rolldicegame.ui.theme.RollDiceTheme
import kotlinx.coroutines.flow.collectLatest

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RollDiceTheme {
                val viewModel: DiceGameViewModel = viewModel(factory = DiceGameViewModel.Factory)
                val state by viewModel.uiState.collectAsStateWithLifecycle()
                val snackbarHostState = remember { SnackbarHostState() }

                LaunchedEffect(viewModel) {
                    viewModel.effects.collectLatest { effect ->
                        when (effect) {
                            is DiceGameEffect.Message -> snackbarHostState.showSnackbar(effect.message)
                        }
                    }
                }

                DiceQuestApp(
                    state = state,
                    catalog = DefaultDiceGameCatalog,
                    snackbarHostState = snackbarHostState,
                    onIntent = viewModel::accept,
                )
            }
        }
    }
}
