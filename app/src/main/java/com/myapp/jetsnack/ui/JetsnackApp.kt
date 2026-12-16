package com.myapp.jetsnack.ui

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.SnackbarHost
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.myapp.jetsnack.ui.components.JetsnackScaffold
import com.myapp.jetsnack.ui.components.JetsnackSnackbar
import com.myapp.jetsnack.ui.components.rememberJetsnackScaffoldState
import com.myapp.jetsnack.ui.home.HomeSections
import com.myapp.jetsnack.ui.home.JetsnackBottomBar
import com.myapp.jetsnack.ui.home.addHomeGraph
import com.myapp.jetsnack.ui.home.composableWithCompositionLocal
import com.myapp.jetsnack.ui.navigation.MainDestinations
import com.myapp.jetsnack.ui.navigation.rememberJetsnackNavController
import com.myapp.jetsnack.ui.snackdetail.SnackDetail
import com.myapp.jetsnack.ui.snackdetail.nonSpatialExpressiveSpring
import com.myapp.jetsnack.ui.snackdetail.spatialExpressiveSpring
import com.myapp.jetsnack.ui.theme.JetsnackTheme

/**
 * Root Comcomposable function for the Jetsnack application.
 *
 * Configures top-level theme settings, state persistence, shared element transitions,
 * and top-level navigation routes between the main container and snack details.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun JetsnackApp() {
    // Apply application custom Material theme styling
    JetsnackTheme {
        val jetsnackNavController = rememberJetsnackNavController()
        
        // Provide continuous shared element transitions across screen destinations
        SharedTransitionLayout {
            CompositionLocalProvider(
                LocalSharedTransitionScope provides this,
            ) {
                NavHost(
                    navController = jetsnackNavController.navController,
                    startDestination = MainDestinations.HOME_ROUTE,
                ) {
                    // Main home screen graph destination
                    composableWithCompositionLocal(
                        route = MainDestinations.HOME_ROUTE,
                    ) { backStackEntry ->
                        MainContainer(
                            onSnackSelected = jetsnackNavController::navigateToSnackDetail,
                        )
                    }
                    
                    // Snack detail screen destination with snackId path parameter & origin query parameter
                    composableWithCompositionLocal(
                        "${MainDestinations.SNACK_DETAIL_ROUTE}/" +
                            "{${MainDestinations.SNACK_ID_KEY}}" +
                            "?origin={${MainDestinations.ORIGIN}}",
                        arguments = listOf(
                            navArgument(MainDestinations.SNACK_ID_KEY) { type = NavType.LongType },
                        ),
                    ) { backStackEntry ->
                        val arguments = requireNotNull(backStackEntry.arguments)
                        val snackId = arguments.getLong(MainDestinations.SNACK_ID_KEY)
                        val origin = arguments.getString(MainDestinations.ORIGIN) ?: ""
                        SnackDetail(
                            snackId = snackId,
                            origin = origin,
                            upPress = jetsnackNavController::upPress,
                        )
                    }
                }
            }
        }
    }
}

/**
 * Main application layout container holding the nested bottom navigation bar,
 * nested navigation routes (Feed, Search, Cart, Profile), and snackbar host.
 *
 * @param modifier Optional [Modifier] for adjusting the container layout.
 * @param onSnackSelected Lambda triggered when a snack item is tapped to navigate to details.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun MainContainer(
    modifier: Modifier = Modifier,
    onSnackSelected: (Long, String, NavBackStackEntry) -> Unit
) {
    val jetsnackScaffoldState = rememberJetsnackScaffoldState()
    val nestedNavController = rememberJetsnackNavController()
    val navBackStackEntry by nestedNavController.navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Resolve CompositionLocal providers for animated shared elements
    val sharedTransitionScope = LocalSharedTransitionScope.current
        ?: throw IllegalStateException("No SharedElementScope found")
    val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current
        ?: throw IllegalStateException("No AnimatedVisibilityScope found")

    JetsnackScaffold(
        bottomBar = {
            with(animatedVisibilityScope) {
                with(sharedTransitionScope) {
                    JetsnackBottomBar(
                        tabs = HomeSections.entries.toTypedArray(),
                        currentRoute = currentRoute ?: HomeSections.FEED.route,
                        navigateToRoute = nestedNavController::navigateToBottomBarRoute,
                        modifier = Modifier
                            .renderInSharedTransitionScopeOverlay(
                                zIndexInOverlay = 1f,
                            )
                            .animateEnterExit(
                                enter = fadeIn(nonSpatialExpressiveSpring()) + slideInVertically(
                                    spatialExpressiveSpring(),
                                ) { it },
                                exit = fadeOut(nonSpatialExpressiveSpring()) + slideOutVertically(
                                    spatialExpressiveSpring(),
                                ) { it },
                            ),
                    )
                }
            }
        },
        modifier = modifier,
        snackbarHost = {
            SnackbarHost(
                hostState = it,
                modifier = Modifier.systemBarsPadding(),
                snackbar = { snackbarData ->
                    JetsnackSnackbar(snackbarData)
                },
            )
        },
        snackBarHostState = jetsnackScaffoldState.snackBarHostState,
    ) { padding ->
        // Nested navigation graph containing bottom bar tab routes
        NavHost(
            navController = nestedNavController.navController,
            startDestination = HomeSections.FEED.route,
        ) {
            addHomeGraph(
                onSnackSelected = onSnackSelected,
                modifier = Modifier
                    .padding(padding)
                    .consumeWindowInsets(padding),
            )
        }
    }
}

/**
 * CompositionLocal providing access to current [AnimatedVisibilityScope] for navigation transitions.
 */
val LocalNavAnimatedVisibilityScope = compositionLocalOf<AnimatedVisibilityScope?> { null }

/**
 * CompositionLocal providing access to current [SharedTransitionScope] for shared element animations.
 */
@OptIn(ExperimentalSharedTransitionApi::class)
val LocalSharedTransitionScope = compositionLocalOf<SharedTransitionScope?> { null }

