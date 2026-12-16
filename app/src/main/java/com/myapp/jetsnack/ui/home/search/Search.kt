package com.myapp.jetsnack.ui.home.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.myapp.jetsnack.model.Filter
import com.myapp.jetsnack.model.SearchCategoryCollection
import com.myapp.jetsnack.model.SearchRepo
import com.myapp.jetsnack.model.SearchSuggestionGroup
import com.myapp.jetsnack.model.Snack
import com.myapp.jetsnack.model.SnackRepo
import com.myapp.jetsnack.ui.components.JetsnackDivider
import com.myapp.jetsnack.ui.components.JetsnackSurface
import com.myapp.jetsnack.ui.theme.JetsnackTheme

/**
 * Top-level Search screen composable for searching snack products by query.
 *
 * Manages query state, focus, asynchronous search execution, and renders active screen state
 * ([SearchDisplay.Categories], [SearchDisplay.Suggestions], [SearchDisplay.Results], or [SearchDisplay.NoResults]).
 *
 * @param onSnackClick Callback triggered when user taps a snack search result item.
 * @param modifier Optional layout modifier.
 * @param state Managed state holder instance created by [rememberSearchState].
 */
@Composable
fun Search(
    onSnackClick: (Long, String) -> Unit,
    modifier: Modifier = Modifier,
    state: SearchState = rememberSearchState()
) {
    JetsnackSurface(modifier = modifier.fillMaxSize()) {
        Column {
            Spacer(modifier = Modifier.statusBarsPadding())
            SearchBar(
                query = state.query,
                onQueryChange = { state.query = it },
                searchFocused = state.focused,
                onSearchFocusChange = { state.focused = it },
                onClearQuery = { state.query = TextFieldValue("") },
                searching = state.searching,
            )
            JetsnackDivider()

            // Execute search query asynchronously whenever search input text changes
            LaunchedEffect(state.query.text) {
                state.searching = true
                state.searchResults = SearchRepo.search(state.query.text)
                state.searching = false
            }

            when (state.searchDisplay) {
                SearchDisplay.Categories -> SearchCategories(
                    categories = state.categories,
                    onCategoryClick = { category -> state.query = TextFieldValue(category) }
                )
                SearchDisplay.Suggestions -> SearchSuggestions(
                    suggestions = state.suggestions,
                    onSuggestionSelect = { suggestion -> state.query = TextFieldValue(suggestion) },
                )
                SearchDisplay.Results -> SearchResults(
                    state.searchResults,
                    onSnackClick,
                )
                SearchDisplay.NoResults -> NoResults(state.query.text)
            }
        }
    }
}

/** Enum defining distinct display modes for the search view. */
enum class SearchDisplay {
    /** Show explore category tiles when search box is unfocused and empty. */
    Categories,
    
    /** Show search query suggestions when search input is focused but empty. */
    Suggestions,
    
    /** Show matching snack item search results. */
    Results,
    
    /** Show fallback view when no search matches were found. */
    NoResults,
}

/** Creates and remembers a [SearchState] instance. */
@Composable
private fun rememberSearchState(
    query: TextFieldValue = TextFieldValue(""),
    focused: Boolean = false,
    searching: Boolean = false,
    categories: List<SearchCategoryCollection> = SearchRepo.getCategories(),
    suggestions: List<SearchSuggestionGroup> = SearchRepo.getSuggestions(),
    filters: List<Filter> = SnackRepo.getFilters(),
    searchResults: List<Snack> = emptyList(),
): SearchState {
    return remember {
        SearchState(
            query = query,
            focused = focused,
            searching = searching,
            categories = categories,
            suggestions = suggestions,
            filters = filters,
            searchResults = searchResults,
        )
    }
}

/** Stable state holder class encapsulating query inputs, focus states, and search results. */
@Stable
class SearchState(
    query: TextFieldValue,
    focused: Boolean,
    searching: Boolean,
    categories: List<SearchCategoryCollection>,
    suggestions: List<SearchSuggestionGroup>,
    filters: List<Filter>,
    searchResults: List<Snack>,
) {
    var query by mutableStateOf(query)
    var focused by mutableStateOf(focused)
    var searching by mutableStateOf(searching)
    var categories by mutableStateOf(categories)
    var suggestions by mutableStateOf(suggestions)
    var filters by mutableStateOf(filters)
    var searchResults by mutableStateOf(searchResults)

    /** Computes active [SearchDisplay] based on query text length and focus state. */
    val searchDisplay: SearchDisplay
        get() = when {
            !focused && query.text.isEmpty() -> SearchDisplay.Categories
            focused && query.text.isEmpty() -> SearchDisplay.Suggestions
            searchResults.isEmpty() -> SearchDisplay.NoResults
            else -> SearchDisplay.Results
        }
}

/** Search input bar composable containing back navigation button, text field, hint text, and loading progress spinner. */
@Composable
private fun SearchBar(
    query: TextFieldValue,
    onQueryChange: (TextFieldValue) -> Unit,
    searchFocused: Boolean,
    onSearchFocusChange: (Boolean) -> Unit,
    onClearQuery: () -> Unit,
    searching: Boolean,
    modifier: Modifier = Modifier,
) {
    val focusRequester = remember { FocusRequester() }
    JetsnackSurface(
        color = JetsnackTheme.colors.uiFloated,
        contentColor = JetsnackTheme.colors.textSecondary,
        shape = MaterialTheme.shapes.small,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .clickable { focusRequester.requestFocus() },
    ) {
        Box(Modifier.fillMaxSize()) {
            if (query.text.isEmpty()) {
                SearchHint()
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxSize()
                    .wrapContentHeight(),
            ) {
                if (searchFocused) {
                    IconButton(onClick = onClearQuery) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            tint = JetsnackTheme.colors.iconPrimary,
                            contentDescription = "Back",
                        )
                    }
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .weight(1f)
                        .focusRequester(focusRequester)
                        .onFocusChanged { onSearchFocusChange(it.isFocused) },
                )
                if (searching) {
                    CircularProgressIndicator(
                        color = JetsnackTheme.colors.iconPrimary,
                        modifier = Modifier
                            .padding(horizontal = 6.dp)
                            .size(36.dp),
                    )
                } else {
                    Spacer(Modifier.width(IconSize))
                }
            }
        }
    }
}

private val IconSize = 48.dp

/** Placeholder search hint text composable shown when query field is empty. */
@Composable
private fun SearchHint() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(),
    ) {
        Icon(
            imageVector = Icons.Default.Search,
            tint = JetsnackTheme.colors.textHelp,
            contentDescription = "Search",
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = "Search Jetsnack",
            color = JetsnackTheme.colors.textHelp,
        )
    }
}

