package com.myapp.jetsnack.ui.snackdetail

import androidx.compose.animation.BoundsTransform
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.ui.geometry.Rect

/**
 * Creates a spatial spring animation spec with expressive damping (0.8f) and high stiffness (380f).
 * Used for shared bounds transitions.
 */
fun <T> spatialExpressiveSpring() = spring<T>(
    dampingRatio = 0.8f,
    stiffness = 380f,
)

/**
 * Creates a non-spatial spring animation spec with stiff damping (1f) and extra high stiffness (1600f).
 * Used for fade in/out transitions during shared element transforms.
 */
fun <T> nonSpatialExpressiveSpring() = spring<T>(
    dampingRatio = 1f,
    stiffness = 1600f,
)

/**
 * Default shared element bounds transformation spec for snack detail transitions using [spatialExpressiveSpring].
 */
@OptIn(ExperimentalSharedTransitionApi::class)
val snackDetailBoundsTransform = BoundsTransform { _, _ ->
    spatialExpressiveSpring<Rect>()
}

