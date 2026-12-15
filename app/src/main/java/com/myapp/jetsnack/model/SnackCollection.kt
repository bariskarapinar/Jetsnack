package com.myapp.jetsnack.model

import androidx.compose.runtime.Immutable

/**
 * Immutable data model representing a grouped collection of snacks.
 *
 * @property id Unique identifier for the snack collection.
 * @property name Title of the collection displayed in feeds (e.g., "Android's picks").
 * @property snacks List of [Snack] items contained in this collection.
 * @property type Visual representation type ([CollectionType]), default is [CollectionType.Normal].
 */
@Immutable
data class SnackCollection(
    val id: Long,
    val name: String,
    val snacks: List<Snack>,
    val type: CollectionType = CollectionType.Normal
)

/**
 * Visual layout presentation style for a snack collection feed section.
 */
enum class CollectionType {
    /** Standard collection layout with regular card sizing. */
    Normal,
    
    /** Highlighted collection layout with larger hero card styling. */
    Highlight
}

/**
 * Mock repository supplying static snack collections, related items, and initial cart items.
 */
object SnackRepo {
    /** Retrieves all main home feed snack collections. */
    fun getSnacks(): List<SnackCollection> = snackCollections
    
    /** Finds a specific [Snack] by its unique [snackId]. */
    fun getSnack(snackId: Long) = snacks.find { it.id == snackId }!!
    
    /** Retrieves collections of snacks related to a given [snackId]. */
    fun getRelated(@Suppress("UNUSED_PARAMETER") snackId: Long) = related
    
    /** Retrieves snack collections recommended based on current cart contents. */
    fun getInspiredByCart() = inspiredByCart
    
    /** Retrieves standard filter options. */
    fun getFilters() = filters
    
    /** Retrieves price range filter options. */
    fun getPriceFilters() = priceFilters
    
    /** Retrieves initial mock cart order lines. */
    fun getCart() = cart
    
    /** Retrieves sorting options. */
    fun getSortFilters() = sortFilters
    
    /** Retrieves category filters. */
    fun getCategoryFilters() = categoryFilters
    
    /** Retrieves default sort option string. */
    fun getSortDefault() = sortDefault
    
    /** Retrieves lifestyle filter options. */
    fun getLifeStyleFilters() = lifeStyleFilters
}

/**
 * Static sample data definitions for feeds, cart, and related collections.
 */


private val tastyTreats = SnackCollection(
    id = 1L,
    name = "Android's picks",
    type = CollectionType.Highlight,
    snacks = snacks.subList(0, 13),
)

private val popular = SnackCollection(
    id = 2L,
    name = "Popular on Jetsnack",
    snacks = snacks.subList(14, 19),
)

private val wfhFavs = tastyTreats.copy(
    id = 3L,
    name = "WFH favourites",
)

private val newlyAdded = popular.copy(
    id = 4L,
    name = "Newly Added",
)

private val exclusive = tastyTreats.copy(
    id = 5L,
    name = "Only on Jetsnack",
)

private val also = tastyTreats.copy(
    id = 6L,
    name = "Customers also bought",
)

private val inspiredByCart = tastyTreats.copy(
    id = 7L,
    name = "Inspired by your cart",
)

private val snackCollections = listOf(
    tastyTreats,
    popular,
    wfhFavs,
    newlyAdded,
    exclusive,
)

private val related = listOf(
    also.copy(id = 8L),
    popular.copy(id = 9L),
)

private val cart = listOf(
    OrderLine(snacks[4], 2),
    OrderLine(snacks[6], 3),
    OrderLine(snacks[8], 1),
)

/**
 * Immutable data representation of an individual item line in an order or shopping cart.
 *
 * @property snack The target [Snack] item.
 * @property count Quantity of this snack in the cart.
 */
@Immutable
data class OrderLine(val snack: Snack, val count: Int)

