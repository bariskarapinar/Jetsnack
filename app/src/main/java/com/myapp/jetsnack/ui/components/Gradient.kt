package com.myapp.jetsnack.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Applies a diagonal linear gradient tint over composable content using the specified [BlendMode].
 *
 * @param colors Gradient color stop ramp.
 * @param blendMode Compositing [BlendMode] (e.g. BlendMode.Darken, BlendMode.Plus).
 */
fun Modifier.diagonalGradientTint(
    colors: List<Color>,
    blendMode: BlendMode
) = drawWithContent {
    drawContent()
    drawRect(
        brush = Brush.linearGradient(colors),
        blendMode = blendMode,
    )
}

/**
 * Draws a horizontal gradient background offset dynamically by a fixed pixel width.
 *
 * @param colors Color list for the horizontal gradient brush.
 * @param width Overall gradient width in pixels.
 * @param offset Pixel shift offset for animating brush positioning.
 */
fun Modifier.offsetGradientBackground(
    colors: List<Color>,
    width: Float,
    offset: Float = 0f
) = background(
    Brush.horizontalGradient(
        colors = colors,
        startX = -offset,
        endX = width - offset,
        tileMode = TileMode.Mirror,
    ),
)

/**
 * Draws an offset horizontal gradient background evaluated dynamically within density layout context.
 *
 * @param colors Color list for the horizontal gradient brush.
 * @param width Lambda providing gradient total width based on density.
 * @param offset Lambda providing offset positioning shift based on density.
 */
fun Modifier.offsetGradientBackground(
    colors: List<Color>,
    width: Density.() -> Float,
    offset: Density.() -> Float = { 0f }
) = drawBehind {
    val actualOffset = offset()
    drawRect(
        Brush.horizontalGradient(
            colors = colors,
            startX = -actualOffset,
            endX = width() - actualOffset,
            tileMode = TileMode.Mirror,
        ),
    )
}

/**
 * Draws a diagonal linear gradient border around the composable shape.
 *
 * @param colors List of gradient stop colors.
 * @param borderSize Thickness of border in Dp (defaults to 2.dp).
 * @param shape Target layout outline shape.
 */
fun Modifier.diagonalGradientBorder(
    colors: List<Color>,
    borderSize: Dp = 2.dp,
    shape: Shape
) = border(
    width = borderSize,
    brush = Brush.linearGradient(colors),
    shape = shape,
)

/**
 * Applies a animated diagonal gradient border that fades alpha in or out depending on [showBorder].
 *
 * @param showBorder True if border colors should be fully visible, false to fade border to transparent.
 * @param colors Color ramp for the border gradient.
 * @param borderSize Border stroke width (defaults to 2.dp).
 * @param shape Corner clip shape.
 */
fun Modifier.fadeInDiagonalGradientBorder(
    showBorder: Boolean,
    colors: List<Color>,
    borderSize: Dp = 2.dp,
    shape: Shape
) = composed {
    val animatedColors = List(colors.size) { i ->
        animateColorAsState(
            if (showBorder) colors[i] else colors[i].copy(alpha = 0f),
            label = "animated color",
        ).value
    }
    diagonalGradientBorder(
        colors = animatedColors,
        borderSize = borderSize,
        shape = shape,
    )
}

