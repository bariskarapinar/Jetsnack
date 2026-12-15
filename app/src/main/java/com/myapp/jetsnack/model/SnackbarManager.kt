package com.myapp.jetsnack.model

import java.util.UUID
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Data model representing a transient user notification message.
 *
 * @property id Unique message identifier.
 * @property message Text message string to display in the snackbar.
 */
data class Message(val id: Long, val message: String)

/**
 * Global singleton manager responsible for queueing and managing snackbar toast messages.
 */
object SnackbarManager {

    private val _messages: MutableStateFlow<List<Message>> = MutableStateFlow(emptyList())
    
    /** Reactive stream of pending messages to be presented to the user. */
    val messages: StateFlow<List<Message>> get() = _messages.asStateFlow()

    /**
     * Posts a new text message to be queued and shown in the UI snackbar.
     *
     * @param messageText Content text for the snackbar message.
     */
    fun showMessage(messageText: String) {
        _messages.update { currentMessages ->
            currentMessages + Message(
                id = UUID.randomUUID().mostSignificantBits,
                message = messageText,
            )
        }
    }

    /**
     * Removes a displayed message from the message queue once it has been consumed by UI.
     *
     * @param messageId Unique ID of the displayed message.
     */
    fun setMessageShown(messageId: Long) {
        _messages.update { currentMessages ->
            currentMessages.filterNot { it.id == messageId }
        }
    }
}

