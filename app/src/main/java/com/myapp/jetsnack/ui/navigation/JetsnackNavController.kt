package com.myapp.jetsnack.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

/**
 * Main navigation destinations and route constants used throughout the [com.myapp.jetsnack.ui.JetsnackApp].
 */
object MainDestinations {
    /** Main home screen container route. */
    const val HOME_ROUTE = "home"
    
    /** Base route for snack details screen. */
    const val SNACK_DETAIL_ROUTE = "snack"
    
    /** Navigation parameter argument key for snack ID. */
    const val SNACK_ID_KEY = "snackId"
    
    /** Navigation parameter argument key for origin screen section. */
    const val ORIGIN = "origin"
}

/**
 * Remembers and creates an instance of [JetsnackNavController].
 *
 * @param navController Optional [NavHostController] instance. Defaults to [rememberNavController].
 * @return A remembered [JetsnackNavController] instance.
 */
@Composable
fun rememberJetsnackNavController(
    navController: NavHostController = rememberNavController()
): JetsnackNavController = remember(navController) {
    JetsnackNavController(navController)
}

/**
 * Controller responsible for encapsulating navigation state and operations for Jetsnack.
 *
 * @property navController The underlying Jetpack Compose [NavHostController].
 */
@Stable
class JetsnackNavController(val navController: NavHostController) {

    // ----------------------------------------------------------
    // Navigation state source of truth & helper methods
    // ----------------------------------------------------------

    /**
     * Navigates back up in the navigation hierarchy.
     */
    fun upPress() {
        navController.navigateUp()
    }

    /**
     * Navigates to a top-level bottom bar route while saving and popping back stack state appropriately.
     *
     * @param route The target destination route string.
     */
    fun navigateToBottomBarRoute(route: String) {
        if (route != navController.currentDestination?.route) {
            navController.navigate(route) {
                launchSingleTop = true
                restoreState = true
                // Pop up backstack to the first destination and save state. This ensures
                // returning to the start destination when pressing back in any other bottom tab.
                popUpTo(findStartDestination(navController.graph).id) {
                    saveState = true
                }
            }
        }
    }

    /**
     * Navigates to details screen for the given snack ID and origin context.
     *
     * @param snackId Unique identifier of the selected snack.
     * @param origin String key identifying the screen/section origin where item was clicked.
     * @param from The current [NavBackStackEntry] used to de-duplicate navigation triggers.
     */
    fun navigateToSnackDetail(snackId: Long, origin: String, from: NavBackStackEntry) {
        // In order to discard duplicated navigation events, we check the Lifecycle state
        if (from.lifecycleIsResumed()) {
            navController.navigate("${MainDestinations.SNACK_DETAIL_ROUTE}/$snackId?origin=$origin")
        }
    }
}

/**
 * Helper extension checking if the [NavBackStackEntry] lifecycle is currently in the RESUMED state.
 *
 * Used to de-duplicate rapid navigation clicks.
 */
private fun NavBackStackEntry.lifecycleIsResumed() =
    this.lifecycle.currentState == Lifecycle.State.RESUMED

/**
 * Helper extension property retrieving the initial start destination node of a navigation graph.
 */
private val NavGraph.startDestination: NavDestination?
    get() = findNode(startDestinationId)

/**
 * Recursively locates the ultimate root start destination inside a nested [NavGraph].
 *
 * @param graph The root navigation destination node to search.
 * @return The resolved root non-graph [NavDestination].
 */
private tailrec fun findStartDestination(graph: NavDestination): NavDestination {
    return if (graph is NavGraph) findStartDestination(graph.startDestination!!) else graph
}

