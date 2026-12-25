package com.halil.ozel.rolldicegame.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.halil.ozel.rolldicegame.R
import com.halil.ozel.rolldicegame.game.DiceGameState
import com.halil.ozel.rolldicegame.game.DiceUpgrade
import com.halil.ozel.rolldicegame.game.UpgradeId

@Composable
fun UpgradePanel(
    state: DiceGameState,
    upgrades: List<DiceUpgrade>,
    onBuyUpgrade: (UpgradeId) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        upgrades.forEach { upgrade ->
            UpgradeRow(
                upgrade = upgrade,
                isOwned = upgrade.id in state.ownedUpgrades,
                canBuy = state.coins >= upgrade.cost,
                onBuy = { onBuyUpgrade(upgrade.id) },
            )
        }
    }
}

@Composable
private fun UpgradeRow(
    upgrade: DiceUpgrade,
    isOwned: Boolean,
    canBuy: Boolean,
    onBuy: () -> Unit,
) {
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                modifier = Modifier.size(62.dp),
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            ) {
                Image(
                    painter = painterResource(id = upgradeDrawable(upgrade.id)),
                    contentDescription = null,
                    modifier = Modifier.padding(12.dp),
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = upgrade.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = upgrade.description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
            Button(
                onClick = onBuy,
                enabled = !isOwned && canBuy,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    contentColor = MaterialTheme.colorScheme.onTertiary,
                    disabledContainerColor = MaterialTheme.colorScheme.outline,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
            ) {
                Text(if (isOwned) "Active" else "${upgrade.cost}")
            }
        }
    }
}

@DrawableRes
private fun upgradeDrawable(id: UpgradeId): Int = when (id) {
    UpgradeId.EXTRA_ATTEMPT -> R.drawable.ic_upgrade_attempt
    UpgradeId.DOUBLE_BOOST -> R.drawable.ic_upgrade_double
    UpgradeId.XP_TRAINING -> R.drawable.ic_upgrade_xp
    UpgradeId.LUCKY_SEVEN -> R.drawable.ic_upgrade_lucky
}
