package com.myapp.jetsnack.ui.components

import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.myapp.jetsnack.ui.theme.JetsnackTheme

/**
 * Custom horizontal divider line component styled for Jetsnack theme standards.
 *
 * @param modifier Optional [Modifier] for adjusting the divider layout.
 * @param color Color of the divider line (defaults to translucent uiBorder).
 * @param thickness Stroke thickness of the divider line (defaults to 1.dp).
 */
@Composable
fun JetsnackDivider(
    modifier: Modifier = Modifier,
    color: Color = JetsnackTheme.colors.uiBorder.copy(alpha = DividerAlpha),
    thickness: Dp = 1.dp,
) {
    HorizontalDivider(
        modifier = modifier,
        color = color,
        thickness = thickness,
    )
}

/** Opacity alpha factor applied to the default divider color (12%). */
private const val DividerAlpha = 0.12f

