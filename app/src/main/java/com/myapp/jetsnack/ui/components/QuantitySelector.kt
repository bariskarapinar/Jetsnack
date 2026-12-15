package com.myapp.jetsnack.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.myapp.jetsnack.ui.theme.JetsnackTheme

/**
 * Interactive quantity increment/decrement selector composable component.
 *
 * Provides animated count transitions using [Crossfade] and gradient-tinted plus/minus icon buttons.
 *
 * @param count Current integer item quantity count value.
 * @param decreaseItemCount Callback triggered when the minus icon button is tapped.
 * @param increaseItemCount Callback triggered when the plus icon button is tapped.
 * @param modifier Optional [Modifier] for layout adjustments.
 */
@Composable
fun QuantitySelector(
    count: Int,
    decreaseItemCount: () -> Unit,
    increaseItemCount: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        // "Qty" label text
        Text(
            text = "Qty",
            style = MaterialTheme.typography.titleMedium,
            color = JetsnackTheme.colors.textSecondary,
            fontWeight = FontWeight.Normal,
            modifier = Modifier
                .padding(end = 18.dp)
                .align(Alignment.CenterVertically),
        )
        
        // Minus / decrease quantity button
        JetsnackGradientTintedIconButton(
            imageVector = Icons.Default.Remove,
            onClick = decreaseItemCount,
            contentDescription = "Decrease",
            modifier = Modifier.align(Alignment.CenterVertically),
        )
        
        // Smooth crossfade animation for updating the numerical count text
        Crossfade(
            targetState = count,
            modifier = Modifier
                .align(Alignment.CenterVertically),
        ) {
            Text(
                text = "$it",
                style = MaterialTheme.typography.titleSmall,
                fontSize = 18.sp,
                color = JetsnackTheme.colors.textPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(min = 24.dp),
            )
        }
        
        // Plus / increase quantity button
        JetsnackGradientTintedIconButton(
            imageVector = Icons.Default.Add,
            onClick = increaseItemCount,
            contentDescription = "Increase",
            modifier = Modifier.align(Alignment.CenterVertically),
        )
    }
}

