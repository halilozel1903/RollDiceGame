package com.halil.ozel.rolldicegame.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.halil.ozel.rolldicegame.R
import com.halil.ozel.rolldicegame.game.DiceGameCatalog
import com.halil.ozel.rolldicegame.game.DiceGameState
import com.halil.ozel.rolldicegame.game.currentStage
import com.halil.ozel.rolldicegame.game.playerLevel

enum class DiceScreen(
    val title: String,
    @param:DrawableRes val icon: Int,
) {
    Play("Play", R.drawable.ic_nav_play),
    Upgrades("Powers", R.drawable.ic_nav_upgrades),
    Badges("Badges", R.drawable.ic_nav_badges),
    History("History", R.drawable.ic_nav_history),
}

@Composable
fun DiceQuestApp(
    state: DiceGameState,
    catalog: DiceGameCatalog,
    snackbarHostState: SnackbarHostState,
    onIntent: (DiceGameIntent) -> Unit,
) {
    var selectedScreen by rememberSaveable { mutableStateOf(DiceScreen.Play) }
    var isResetDialogVisible by rememberSaveable { mutableStateOf(false) }

    if (isResetDialogVisible) {
        ResetDialog(
            onConfirm = {
                isResetDialogVisible = false
                onIntent(DiceGameIntent.ResetClicked)
            },
            onDismiss = { isResetDialogVisible = false },
        )
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        bottomBar = {
            DiceNavigationBar(
                selectedScreen = selectedScreen,
                onSelected = { selectedScreen = it },
            )
        },
    ) { scaffoldPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(scaffoldPadding),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Header(
                    state = state,
                    catalog = catalog,
                    onReset = { isResetDialogVisible = true },
                )
            }

            when (selectedScreen) {
                DiceScreen.Play -> {
                    item {
                        DiceBoard(
                            state = state,
                            onRoll = { onIntent(DiceGameIntent.RollClicked) },
                            onExtraRoll = { onIntent(DiceGameIntent.ExtraRollClicked) },
                        )
                    }
                    item {
                        StageProgress(state = state, catalog = catalog)
                    }
                    item {
                        FeatureOverview(
                            state = state,
                            catalog = catalog,
                            onScreenSelected = { selectedScreen = it },
                        )
                    }
                }

                DiceScreen.Upgrades -> {
                    item {
                        SectionTitle(title = "Upgrades", subtitle = "Turn coins into permanent advantages.")
                    }
                    item {
                        UpgradePanel(
                            state = state,
                            upgrades = catalog.upgrades,
                            onBuyUpgrade = { onIntent(DiceGameIntent.UpgradeClicked(it)) },
                        )
                    }
                }

                DiceScreen.Badges -> {
                    item {
                        SectionTitle(title = "Badge Collection", subtitle = "Each achievement has its own icon and reward.")
                    }
                    item {
                        BadgePanel(
                            badges = catalog.badges,
                            unlocked = state.unlockedBadges,
                        )
                    }
                }

                DiceScreen.History -> {
                    item {
                        SectionTitle(title = "Roll History", subtitle = "Review recent rolls and your streak.")
                    }
                    item {
                        HistoryPanel(state = state)
                    }
                }
            }
        }
    }
}

@Composable
private fun DiceNavigationBar(
    selectedScreen: DiceScreen,
    onSelected: (DiceScreen) -> Unit,
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp,
    ) {
        DiceScreen.entries.forEach { screen ->
            NavigationBarItem(
                selected = selectedScreen == screen,
                onClick = { onSelected(screen) },
                icon = {
                    Image(
                        painter = painterResource(id = screen.icon),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                    )
                },
                label = {
                    Text(
                        text = screen.title,
                        maxLines = 1,
                    )
                },
            )
        }
    }
}

@Composable
private fun Header(
    state: DiceGameState,
    catalog: DiceGameCatalog,
    onReset: () -> Unit,
) {
    val stage = state.currentStage(catalog)

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shadowElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Roll Dice Quest",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Black,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = stage.title,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = onReset,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    ),
                ) {
                    Text("Reset")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                StatPill(label = "Table", value = "${stage.number}/${catalog.stages.size}", modifier = Modifier.weight(1f))
                StatPill(label = "Player", value = "Lv ${state.playerLevel(catalog)}", modifier = Modifier.weight(1f))
                StatPill(label = "Coin", value = state.coins.toString(), modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun SectionTitle(
    title: String,
    subtitle: String,
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Black,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
fun StatPill(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    containerColor: Color? = null,
) {
    Surface(
        modifier = modifier.height(62.dp),
        shape = RoundedCornerShape(8.dp),
        color = containerColor ?: MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = label,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ResetDialog(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Start over?") },
        text = { Text("Your coins, powers and badges will be lost.") },
        confirmButton = { TextButton(onClick = onConfirm) { Text("Start over") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}
