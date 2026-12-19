package com.myapp.jetsnack.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.myapp.jetsnack.ui.theme.JetsnackTheme

/**
 * Circular icon button styled with a gradient border and dynamic gradient color tinting.
 *
 * @param imageVector [ImageVector] for the icon glyph to render.
 * @param onClick Action callback executed when tapped.
 * @param contentDescription Accessibility description string for screen readers.
 * @param modifier Optional [Modifier] for adjusting icon button layout.
 * @param colors Gradient colors applied to the border and icon tint.
 */
@Composable
fun JetsnackGradientTintedIconButton(
    imageVector: ImageVector,
    onClick: () -> Unit,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    colors: List<Color> = JetsnackTheme.colors.interactiveSecondary,
) {
    val interactionSource = remember { MutableInteractionSource() }

    // Gradient border around circular icon surface
    val border = Modifier.fadeInDiagonalGradientBorder(
        showBorder = true,
        colors = JetsnackTheme.colors.interactiveSecondary,
        shape = CircleShape,
    )
    val pressed by interactionSource.collectIsPressedAsState()
    
    // Switch background between offset gradient when pressed and static UI surface when idle
    val background = if (pressed) {
        Modifier.offsetGradientBackground(colors, 200f, 0f)
    } else {
        Modifier.background(JetsnackTheme.colors.uiBackground)
    }
    
    val blendMode = if (JetsnackTheme.colors.isDark) BlendMode.Darken else BlendMode.Plus
    val modifierColor = if (pressed) {
        Modifier.diagonalGradientTint(
            colors = listOf(
                JetsnackTheme.colors.textSecondary,
                JetsnackTheme.colors.textSecondary,
            ),
            blendMode = blendMode,
        )
    } else {
        Modifier.diagonalGradientTint(
            colors = colors,
            blendMode = blendMode,
        )
    }
    Surface(
        modifier = modifier
            .clickable(
                onClick = onClick,
                interactionSource = interactionSource,
                indication = null,
            )
            .clip(CircleShape)
            .then(border)
            .then(background),
        color = Color.Transparent,
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = contentDescription,
            modifier = modifierColor,
        )
    }
}

