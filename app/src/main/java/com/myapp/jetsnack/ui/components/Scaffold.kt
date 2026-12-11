package com.myapp.jetsnack.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.myapp.jetsnack.model.SnackbarManager
import com.myapp.jetsnack.ui.theme.JetsnackTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Custom application scaffold component wrapping [Scaffold] and enforcing [JetsnackTheme] color standards.
 *
 * @param modifier Optional [Modifier] for scaffold layout adjustments.
 * @param snackBarHostState [SnackbarHostState] instance for managing snackbars.
 * @param topBar Composable top app bar slot.
 * @param bottomBar Composable bottom navigation bar slot.
 * @param snackbarHost Composable slot for the snackbar host container.
 * @param floatingActionButton Composable floating action button slot.
 * @param floatingActionButtonPosition FAB alignment position on screen.
 * @param backgroundColor Surface background color (defaults to uiBackground).
 * @param contentColor Text/icon content color (defaults to textSecondary).
 * @param content Main layout body content receiving inner scaffold [PaddingValues].
 */
@Composable
fun JetsnackScaffold(
    modifier: Modifier = Modifier,
    snackBarHostState: SnackbarHostState = remember { SnackbarHostState() },
    topBar: @Composable (() -> Unit) = {},
    bottomBar: @Composable (() -> Unit) = {},
    snackbarHost: @Composable (SnackbarHostState) -> Unit = { SnackbarHost(it) },
    floatingActionButton: @Composable (() -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    backgroundColor: Color = JetsnackTheme.colors.uiBackground,
    contentColor: Color = JetsnackTheme.colors.textSecondary,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = topBar,
        bottomBar = bottomBar,
        snackbarHost = { snackbarHost(snackBarHostState) },
        floatingActionButton = floatingActionButton,
        floatingActionButtonPosition = floatingActionButtonPosition,
        containerColor = backgroundColor,
        contentColor = contentColor,
        content = content,
    )
}

/**
 * Remembers and creates an instance of [JetsnackScaffoldState] bound to [SnackbarManager].
 *
 * @param snackBarHostState The underlying [SnackbarHostState].
 * @param snackbarManager Singleton manager dispatching message events.
 * @param coroutineScope Scope for launching flow collection tasks.
 * @return A remembered [JetsnackScaffoldState].
 */
@Composable
fun rememberJetsnackScaffoldState(
    snackBarHostState: SnackbarHostState = remember { SnackbarHostState() },
    snackbarManager: SnackbarManager = SnackbarManager,
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
): JetsnackScaffoldState = remember(snackBarHostState, snackbarManager, coroutineScope) {
    JetsnackScaffoldState(snackBarHostState, snackbarManager, coroutineScope)
}

/**
 * State holder for scaffold interactions, automatically observing pending messages from [SnackbarManager].
 *
 * @property snackBarHostState Wrapped Material [SnackbarHostState].
 * @param snackbarManager Message stream source.
 * @param coroutineScope Scope executing message collection.
 */
@Stable
class JetsnackScaffoldState(
    val snackBarHostState: SnackbarHostState,
    private val snackbarManager: SnackbarManager,
    coroutineScope: CoroutineScope,
) {
    // Process incoming snackbar messages from SnackbarManager
    init {
        coroutineScope.launch {
            snackbarManager.messages.collect { currentMessages ->
                if (currentMessages.isNotEmpty()) {
                    val message = currentMessages[0]
                    val text = message.message

                    // Notify the SnackbarManager so it can remove the current message from the queue
                    snackbarManager.setMessageShown(message.id)

                    // Display the snackbar on screen; showSnackbar suspends until dismissed
                    snackBarHostState.showSnackbar(text)
                }
            }
        }
    }
}

