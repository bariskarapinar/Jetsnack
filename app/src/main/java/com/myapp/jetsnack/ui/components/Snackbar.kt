package com.myapp.jetsnack.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarData
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.myapp.jetsnack.ui.theme.JetsnackTheme

/**
 * Branded snackbar component wrapper applying custom theme colors and typography styling.
 *
 * @param snackbarData Data payload containing message text and action callbacks.
 * @param modifier Optional [Modifier] for layout positioning.
 * @param actionOnNewLine Whether to place action button on a separate line below the text message.
 * @param shape Corner clip shape of the snackbar surface.
 * @param backgroundColor Container background color.
 * @param contentColor Text message color.
 * @param actionColor Action button text color.
 */
@Composable
fun JetsnackSnackbar(
    snackbarData: SnackbarData,
    modifier: Modifier = Modifier,
    actionOnNewLine: Boolean = false,
    shape: Shape = MaterialTheme.shapes.small,
    backgroundColor: Color = JetsnackTheme.colors.uiBackground,
    contentColor: Color = JetsnackTheme.colors.textSecondary,
    actionColor: Color = JetsnackTheme.colors.brand,
) {
    Snackbar(
        snackbarData = snackbarData,
        modifier = modifier,
        actionOnNewLine = actionOnNewLine,
        shape = shape,
        containerColor = backgroundColor,
        contentColor = contentColor,
        actionColor = actionColor,
    )
}

