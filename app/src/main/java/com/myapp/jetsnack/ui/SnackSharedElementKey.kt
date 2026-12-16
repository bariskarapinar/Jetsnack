package com.myapp.jetsnack.ui

/**
 * Key used to match elements across screens during shared element transition animations.
 *
 * @property snackId Unique identifier of the snack associated with this shared element.
 * @property origin Origin screen or section identifier (e.g., feed item, collection card).
 * @property type The type of UI element being animated (image, title, background, etc.).
 */
data class SnackSharedElementKey(
    val snackId: Long,
    val origin: String,
    val type: SnackSharedElementType
)

/**
 * Enumeration of distinct UI elements supported by shared element transition animations.
 */
enum class SnackSharedElementType {
    /** Overall element bounding layout box. */
    Bounds,
    
    /** Snack thumbnail or detail image. */
    Image,
    
    /** Snack main title typography element. */
    Title,
    
    /** Snack secondary tagline typography element. */
    Tagline,
    
    /** Card or surface container background. */
    Background
}

