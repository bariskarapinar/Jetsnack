package com.myapp.jetsnack.model

import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableStateOf

/**
 * Mutable filter state holder used across search and filter screens.
 *
 * @property name Display label of the filter option.
 * @param enabled Initial selection state (true if enabled/selected).
 * @property icon Optional drawable resource ID for an associated icon.
 */
@Stable
class Filter(
    val name: String,
    enabled: Boolean = false,
    val icon: Int? = null
) {
    /** Reactive state holding whether this filter is active. */
    val enabled = mutableStateOf(enabled)
}

/** Predefined list of general dietary/taste filters. */
val filters = listOf(
    Filter(name = "Organic"),
    Filter(name = "Gluten-free"),
    Filter(name = "Dairy-free"),
    Filter(name = "Sweet"),
    Filter(name = "Savory"),
)

/** Predefined list of price tier filters. */
val priceFilters = listOf(
    Filter(name = "$"),
    Filter(name = "$$"),
    Filter(name = "$$$"),
    Filter(name = "$$$$"),
)

/** Predefined list of sort criteria filters. */
val sortFilters = listOf(
    Filter(name = "Android's favorite (default)"),
    Filter(name = "Rating"),
    Filter(name = "Alphabetical"),
)

/** Predefined list of snack category filters. */
val categoryFilters = listOf(
    Filter(name = "Chips & crackers"),
    Filter(name = "Fruit snacks"),
    Filter(name = "Desserts"),
    Filter(name = "Nuts"),
)

/** Predefined list of lifestyle dietary filters. */
val lifeStyleFilters = listOf(
    Filter(name = "Organic"),
    Filter(name = "Gluten-free"),
    Filter(name = "Dairy-free"),
    Filter(name = "Sweet"),
    Filter(name = "Savory"),
)

/** Default active sort option selection string. */
var sortDefault = sortFilters.get(0).name

