package com.myapp.jetsnack.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Custom Material 3 shapes specification for Jetsnack components.
 *
 * - Small: Fully pill-shaped / rounded corners (50%).
 * - Medium: Moderately rounded corners (20dp) for cards and surfaces.
 * - Large: Sharp square corners (0dp) for full-screen panels or containers.
 */
val Shapes = Shapes(
    small = RoundedCornerShape(percent = 50),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(0.dp),
)

