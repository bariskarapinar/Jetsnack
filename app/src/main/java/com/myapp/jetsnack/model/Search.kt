package com.myapp.jetsnack.model

import androidx.compose.runtime.Immutable
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

/**
 * Mock repository managing search categories, query suggestions, and simulated async search requests.
 */
object SearchRepo {
    /** Returns available search category collections. */
    fun getCategories(): List<SearchCategoryCollection> = searchCategoryCollections
    
    /** Returns static list of recent and popular search suggestions. */
    fun getSuggestions(): List<SearchSuggestionGroup> = searchSuggestions
    
    /**
     * Performs a search query against available snacks asynchronously with simulated network delay.
     *
     * @param query Search query string entered by the user.
     * @return List of matching [Snack] items.
     */
    suspend fun search(query: String): List<Snack> = withContext(Dispatchers.Default) {
        delay(200L) // Simulate network/database latency
        snacks.filter { it.name.contains(query, ignoreCase = true) }
    }
}

/**
 * Group of search categories under a single collection header.
 *
 * @property id Unique collection ID.
 * @property name Group header title (e.g., "Categories", "Lifestyles").
 * @property categories List of [SearchCategory] items within this collection.
 */
@Immutable
data class SearchCategoryCollection(val id: Long, val name: String, val categories: List<SearchCategory>)

/**
 * Visual category tile model used in search screen explore grids.
 *
 * @property name Category title.
 * @property imageUrl Image background URL string.
 */
@Immutable
data class SearchCategory(val name: String, val imageUrl: String)

/**
 * Group of search suggestions presented in lists.
 *
 * @property id Group identifier.
 * @property name Header label for the suggestion group (e.g., "Recent searches").
 * @property suggestions List of suggestion text strings.
 */
@Immutable
data class SearchSuggestionGroup(val id: Long, val name: String, val suggestions: List<String>)


/**
 * Static data
 */

private val searchCategoryCollections = listOf(
    SearchCategoryCollection(
        id = 0L,
        name = "Categories",
        categories = listOf(
            SearchCategory(
                name = "Chips & crackers",
                imageUrl = "https://source.unsplash.com/300x300/?chips",
            ),
            SearchCategory(
                name = "Fruit snacks",
                imageUrl = "https://source.unsplash.com/300x300/?fruit",
            ),
            SearchCategory(
                name = "Desserts",
                imageUrl = "https://source.unsplash.com/300x300/?dessert",
            ),
            SearchCategory(
                name = "Nuts",
                imageUrl = "https://source.unsplash.com/300x300/?nuts",
            ),
        ),
    ),
    SearchCategoryCollection(
        id = 1L,
        name = "Lifestyles",
        categories = listOf(
            SearchCategory(
                name = "Organic",
                imageUrl = "https://source.unsplash.com/300x300/?organic",
            ),
            SearchCategory(
                name = "Gluten Free",
                imageUrl = "https://source.unsplash.com/300x300/?glutenfree",
            ),
            SearchCategory(
                name = "Paleo",
                imageUrl = "https://source.unsplash.com/300x300/?paleo",
            ),
            SearchCategory(
                name = "Vegan",
                imageUrl = "https://source.unsplash.com/300x300/?vegan",
            ),
            SearchCategory(
                name = "Vegetarian",
                imageUrl = "https://source.unsplash.com/300x300/?vegetarian",
            ),
            SearchCategory(
                name = "Whole30",
                imageUrl = "https://source.unsplash.com/300x300/?whole30",
            ),
        ),
    ),
)

private val searchSuggestions = listOf(
    SearchSuggestionGroup(
        id = 0L,
        name = "Recent searches",
        suggestions = listOf(
            "Cheese",
            "Apple Sauce",
        ),
    ),
    SearchSuggestionGroup(
        id = 1L,
        name = "Popular searches",
        suggestions = listOf(
            "Organic",
            "Gluten Free",
            "Paleo",
            "Vegan",
            "Vegitarian",
            "Whole30",
        ),
    ),
)
