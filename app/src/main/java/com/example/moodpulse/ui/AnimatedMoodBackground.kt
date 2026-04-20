package com.example.moodpulse.ui

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AnimatedMoodBackground(
    palette: MoodPalette,
    modifier: Modifier = Modifier,
) {
    val transition = rememberInfiniteTransition(label = "bg")
    val t by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6500),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "t",
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        val driftX = w * 0.12f * sin(t * (2f * Math.PI).toFloat())
        val driftY = h * 0.12f * cos(t * (2f * Math.PI).toFloat())

        drawRect(
            brush = Brush.linearGradient(
                colors = listOf(
                    palette.c1,
                    palette.c2,
                    palette.c3,
                    palette.c4,
                ),
                start = Offset(0f + driftX, 0f + driftY),
                end = Offset(w - driftX, h - driftY),
                tileMode = TileMode.Clamp,
            ),
        )

        // soft “pulse” bloom
        drawCircle(
            color = palette.accent.copy(alpha = 0.12f),
            radius = (w.coerceAtLeast(h) * (0.42f + 0.06f * t)),
            center = Offset(w * (0.75f - 0.06f * t), h * (0.25f + 0.06f * t)),
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.06f),
            radius = (w.coerceAtLeast(h) * (0.32f + 0.05f * (1f - t))),
            center = Offset(w * (0.28f + 0.04f * t), h * (0.78f - 0.04f * t)),
        )
    }
}

