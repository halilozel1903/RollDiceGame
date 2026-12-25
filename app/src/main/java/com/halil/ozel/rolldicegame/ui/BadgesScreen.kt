package com.halil.ozel.rolldicegame.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.halil.ozel.rolldicegame.R
import com.halil.ozel.rolldicegame.game.Badge
import com.halil.ozel.rolldicegame.game.BadgeId

@Composable
fun BadgePanel(
    badges: List<Badge>,
    unlocked: Set<BadgeId>,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        badges.chunked(2).forEach { rowBadges ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                rowBadges.forEach { badge ->
                    BadgeCard(
                        badge = badge,
                        isUnlocked = badge.id in unlocked,
                        modifier = Modifier.weight(1f),
                    )
                }
                if (rowBadges.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun BadgeCard(
    badge: Badge,
    isUnlocked: Boolean,
    modifier: Modifier = Modifier,
) {
    val containerColor = if (isUnlocked) {
        MaterialTheme.colorScheme.tertiaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    val titleColor = if (isUnlocked) {
        MaterialTheme.colorScheme.onTertiaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        modifier = modifier.heightIn(min = 172.dp),
        shape = RoundedCornerShape(8.dp),
        color = containerColor,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(id = badgeDrawable(badge.id)),
                contentDescription = null,
                modifier = Modifier
                    .size(58.dp)
                    .alpha(if (isUnlocked) 1f else 0.42f),
            )
            Spacer(modifier = Modifier.height(12.dp))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Text(
                    text = badge.title,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Black,
                    color = titleColor,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = badge.description,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = "+${badge.xpReward} XP  +${badge.coinReward} coins",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@DrawableRes
private fun badgeDrawable(id: BadgeId): Int = when (id) {
    BadgeId.FIRST_ROLL -> R.drawable.ic_badge_first_roll
    BadgeId.DOUBLE_STRIKE -> R.drawable.ic_badge_double
    BadgeId.PERFECT_TWELVE -> R.drawable.ic_badge_twelve
    BadgeId.LUCKY_SEVEN -> R.drawable.ic_badge_lucky_seven
    BadgeId.COMBO_MASTER -> R.drawable.ic_badge_combo
    BadgeId.COIN_KEEPER -> R.drawable.ic_badge_coin
    BadgeId.STAGE_FIVE -> R.drawable.ic_badge_stage
    BadgeId.FINAL_TABLE -> R.drawable.ic_badge_final
}
