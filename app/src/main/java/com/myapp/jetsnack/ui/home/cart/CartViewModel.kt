package com.myapp.jetsnack.ui.home.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.myapp.jetsnack.model.CartRepo
import com.myapp.jetsnack.model.OrderLine
import com.myapp.jetsnack.model.SnackRepo
import com.myapp.jetsnack.model.SnackbarManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * ViewModel managing cart order lines state, quantity changes, item removal, and checkout actions.
 *
 * @property snackbarManager Manager for posting toast notification messages.
 * @property cartRepo Repository source for cart state flows and mutations.
 */
class CartViewModel(
    private val snackbarManager: SnackbarManager,
    private val cartRepo: CartRepo = CartRepo
) : ViewModel() {

    /** State flow of active cart [OrderLine] items. */
    val orderLines: StateFlow<List<OrderLine>> = cartRepo.orderLines

    private var requestCount = 0
    
    /** Simulates transient request failures every 5 requests to test snackbar error notifications. */
    private fun shouldRandomlyFail(): Boolean = ++requestCount % 5 == 0

    /**
     * Increments quantity count for specified [snackId].
     *
     * @param snackId Unique ID of snack item to increment.
     */
    fun increaseSnackCount(snackId: Long) {
        if (!shouldRandomlyFail()) {
            val currentCount = orderLines.value.first { it.snack.id == snackId }.count
            cartRepo.updateSnackCount(snackId, currentCount + 1)
        } else {
            snackbarManager.showMessage("Could not increase count. Please try again.")
        }
    }

    /**
     * Decrements quantity count for specified [snackId] or removes item if count reaches 0.
     *
     * @param snackId Unique ID of snack item to decrement.
     */
    fun decreaseSnackCount(snackId: Long) {
        if (!shouldRandomlyFail()) {
            val currentCount = orderLines.value.first { it.snack.id == snackId }.count
            if (currentCount == 1) {
                removeSnack(snackId)
            } else {
                cartRepo.updateSnackCount(snackId, currentCount - 1)
            }
        } else {
            snackbarManager.showMessage("Could not decrease count. Please try again.")
        }
    }

    /**
     * Removes snack item entirely from the shopping cart.
     *
     * @param snackId Unique ID of target snack.
     */
    fun removeSnack(snackId: Long) {
        cartRepo.removeSnack(snackId)
    }

    /**
     * Executes checkout action by clearing cart items and displaying a confirmation snackbar message.
     */
    fun checkout() {
        cartRepo.clearCart()
        snackbarManager.showMessage("Ordered! Thank you for your purchase.")
    }

    companion object {
        /** Creates ViewModelProvider.Factory for constructing [CartViewModel] instances. */
        fun provideFactory(
            snackbarManager: SnackbarManager = SnackbarManager,
            cartRepo: CartRepo = CartRepo,
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return CartViewModel(snackbarManager, cartRepo) as T
            }
        }
    }
}

