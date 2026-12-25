package com.halil.ozel.rolldicegame.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

private val DieRed = Color(0xFFC62828)
private val DieEdge = Color(0xFF8E1B1B)

/** The columns and rows of the pips on each face, on a 3 by 3 grid. */
private val Pips = mapOf(
    1 to listOf(1 to 1),
    2 to listOf(0 to 0, 2 to 2),
    3 to listOf(0 to 0, 1 to 1, 2 to 2),
    4 to listOf(0 to 0, 2 to 0, 0 to 2, 2 to 2),
    5 to listOf(0 to 0, 2 to 0, 1 to 1, 0 to 2, 2 to 2),
    6 to listOf(0 to 0, 2 to 0, 0 to 1, 2 to 1, 0 to 2, 2 to 2),
)

@Composable
fun DieFace(face: Int, modifier: Modifier = Modifier) {
    AnimatedContent(
        targetState = face,
        label = "die-face",
        modifier = modifier.aspectRatio(1f).semantics { contentDescription = "Die $face" },
    ) { target ->
        Canvas(Modifier.fillMaxSize().padding(8.dp)) {
            val corner = CornerRadius(size.width * 0.18f)
            drawRoundRect(DieEdge, cornerRadius = corner)
            drawRoundRect(DieRed, size = size.copy(height = size.height * 0.96f), cornerRadius = corner)
            Pips.getValue(target).forEach { (column, row) ->
                drawCircle(
                    color = Color.White,
                    radius = size.width * 0.085f,
                    center = Offset(size.width * (0.25f + 0.25f * column), size.height * (0.23f + 0.25f * row)),
                )
            }
        }
    }
}
