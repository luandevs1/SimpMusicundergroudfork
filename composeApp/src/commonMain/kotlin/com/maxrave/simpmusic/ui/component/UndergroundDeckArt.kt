/*
 * SimpFork Underground — original artwork component.
 * Drawn with Compose Canvas so it works on Android without SVG decoding.
 */
package com.maxrave.simpmusic.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate

/**
 * A small, scalable skate-deck mascot: muted ink, aged bone and worn clay.
 * It is intentionally vector-drawn at runtime; no platform-specific image decoder is involved.
 */
@Composable
fun UndergroundDeckArt(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val center = Offset(w * 0.53f, h * 0.50f)
        val ink = Color(0xFF20241C)
        val olive = Color(0xFF777553)
        val bone = Color(0xFFE0D6BD)
        val clay = Color(0xFFA96F50)
        val dust = Color(0xFFB9AD90)

        drawCircle(
            color = olive.copy(alpha = 0.24f),
            radius = w * 0.47f,
            center = center,
        )
        drawLine(
            color = dust.copy(alpha = 0.42f),
            start = Offset(w * 0.08f, h * 0.78f),
            end = Offset(w * 0.29f, h * 0.67f),
            strokeWidth = w * 0.018f,
        )
        drawLine(
            color = clay.copy(alpha = 0.8f),
            start = Offset(w * 0.72f, h * 0.16f),
            end = Offset(w * 0.91f, h * 0.08f),
            strokeWidth = w * 0.022f,
        )

        rotate(degrees = -13f, pivot = center) {
            val left = w * 0.28f
            val top = h * 0.04f
            val deckWidth = w * 0.48f
            val deckHeight = h * 0.91f

            drawRoundRect(
                color = clay,
                topLeft = Offset(left - w * 0.025f, top),
                size = Size(deckWidth + w * 0.05f, deckHeight),
                cornerRadius = CornerRadius(w * 0.20f, w * 0.20f),
            )
            drawRoundRect(
                color = bone,
                topLeft = Offset(left, top + h * 0.018f),
                size = Size(deckWidth, deckHeight - h * 0.036f),
                cornerRadius = CornerRadius(w * 0.18f, w * 0.18f),
            )
            drawRoundRect(
                color = ink,
                topLeft = Offset(left + w * 0.035f, top + h * 0.05f),
                size = Size(deckWidth - w * 0.07f, deckHeight - h * 0.10f),
                cornerRadius = CornerRadius(w * 0.15f, w * 0.15f),
            )

            // Monster eyes and crooked grin printed onto the deck.
            drawCircle(
                color = bone,
                radius = w * 0.052f,
                center = Offset(w * 0.445f, h * 0.34f),
            )
            drawCircle(
                color = bone,
                radius = w * 0.052f,
                center = Offset(w * 0.585f, h * 0.34f),
            )
            drawCircle(
                color = ink,
                radius = w * 0.021f,
                center = Offset(w * 0.458f, h * 0.345f),
            )
            drawCircle(
                color = ink,
                radius = w * 0.021f,
                center = Offset(w * 0.598f, h * 0.345f),
            )

            val grin = Path().apply {
                moveTo(w * 0.39f, h * 0.44f)
                cubicTo(w * 0.45f, h * 0.57f, w * 0.60f, h * 0.58f, w * 0.66f, h * 0.43f)
            }
            drawPath(
                path = grin,
                color = clay,
                style = Stroke(width = w * 0.035f),
            )
            drawLine(
                color = bone,
                start = Offset(w * 0.48f, h * 0.49f),
                end = Offset(w * 0.49f, h * 0.53f),
                strokeWidth = w * 0.018f,
            )
            drawLine(
                color = bone,
                start = Offset(w * 0.56f, h * 0.50f),
                end = Offset(w * 0.56f, h * 0.54f),
                strokeWidth = w * 0.018f,
            )

            // Worn deck bolts and a torn-print stripe.
            drawCircle(clay, radius = w * 0.018f, center = Offset(w * 0.515f, h * 0.13f))
            drawCircle(clay, radius = w * 0.018f, center = Offset(w * 0.515f, h * 0.85f))
            drawLine(
                color = dust.copy(alpha = 0.75f),
                start = Offset(w * 0.39f, h * 0.69f),
                end = Offset(w * 0.65f, h * 0.66f),
                strokeWidth = w * 0.012f,
            )
        }

        // Small rough-print marks keep the art from reading as a clean app icon.
        drawLine(clay, Offset(w * 0.11f, h * 0.26f), Offset(w * 0.21f, h * 0.20f), w * 0.018f)
        drawLine(bone.copy(alpha = 0.8f), Offset(w * 0.78f, h * 0.78f), Offset(w * 0.93f, h * 0.73f), w * 0.014f)
        drawCircle(clay, radius = w * 0.018f, center = Offset(w * 0.18f, h * 0.87f))
        drawCircle(bone.copy(alpha = 0.8f), radius = w * 0.012f, center = Offset(w * 0.84f, h * 0.25f))
    }
}
