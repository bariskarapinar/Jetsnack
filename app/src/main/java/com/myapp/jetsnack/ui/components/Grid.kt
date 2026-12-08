package com.myapp.jetsnack.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout

/**
 * Custom multi-column vertical grid layout composable.
 *
 * Measures and lays out children vertically across evenly divided horizontal [columns].
 *
 * @param modifier Optional [Modifier] for grid layout customization.
 * @param columns Number of equal-width vertical columns to distribute content into (defaults to 2).
 * @param content Composable slot containing grid children items.
 */
@Composable
fun VerticalGrid(
    modifier: Modifier = Modifier,
    columns: Int = 2,
    content: @Composable () -> Unit
) {
    Layout(
        content = content,
        modifier = modifier,
    ) { measurables, constraints ->
        val itemWidth = constraints.maxWidth / columns

        // Keep given height constraints, but set an exact width per column
        val itemConstraints = constraints.copy(
            minWidth = itemWidth,
            maxWidth = itemWidth,
        )

        // Measure each child item with calculated item constraints
        val placeables = measurables.map { it.measure(itemConstraints) }

        // Track each column's accumulated height to compute maximum total layout height
        val columnHeights = Array(columns) { 0 }
        placeables.forEachIndexed { index, placeable ->
            val column = index % columns
            columnHeights[column] += placeable.height
        }

        val height = (columnHeights.maxOrNull() ?: constraints.minHeight)
            .coerceAtMost(constraints.maxHeight)

        layout(
            width = constraints.maxWidth,
            height = height,
        ) {
            // Track the Y coordinate accumulated per column while placing items
            val columnY = Array(columns) { 0 }
            placeables.forEachIndexed { index, placeable ->
                val column = index % columns
                placeable.placeRelative(
                    x = column * itemWidth,
                    y = columnY[column],
                )
                columnY[column] += placeable.height
            }
        }
    }
}

