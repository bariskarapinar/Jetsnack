package com.myapp.jetsnack.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.myapp.jetsnack.ui.theme.JetsnackTheme

/**
 * Custom elevated card container component wrapping [JetsnackSurface].
 *
 * Provides default medium rounded corners, background coloring, content typography color,
 * drop shadow elevation, and optional outline borders.
 *
 * @param modifier Optional [Modifier] for adjusting the card layout.
 * @param shape Card border corner shape (defaults to medium rounded shape).
 * @param color Card surface background color.
 * @param contentColor Default color for text/icons displayed within the card.
 * @param border Optional outline border stroke.
 * @param elevation Shadow depth elevation in Dp (defaults to 4.dp).
 * @param content Composable slot for the card content hierarchy.
 */
@Composable
fun JetsnackCard(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    color: Color = JetsnackTheme.colors.uiBackground,
    contentColor: Color = JetsnackTheme.colors.textPrimary,
    border: BorderStroke? = null,
    elevation: Dp = 4.dp,
    content: @Composable () -> Unit,
) {
    JetsnackSurface(
        modifier = modifier,
        shape = shape,
        color = color,
        contentColor = contentColor,
        elevation = elevation,
        border = border,
        content = content,
    )
}

