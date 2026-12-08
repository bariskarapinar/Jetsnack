package com.myapp.jetsnack.model

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Singleton repository managing active shopping cart order lines state.
 *
 * Exposes a reactive state flow of current order items and provides mutation operations
 * to add, remove, update quantities, or empty the cart.
 */
object CartRepo {
    private val _orderLines = MutableStateFlow<List<OrderLine>>(emptyList())
    
    /** Reactive stream of active cart [OrderLine] items. */
    val orderLines: StateFlow<List<OrderLine>> = _orderLines.asStateFlow()

    /**
     * Adds a snack to the cart or increments its count if already present.
     *
     * @param snack The [Snack] to add.
     * @param count Number of units to add (default is 1).
     */
    fun addSnack(snack: Snack, count: Int = 1) {
        _orderLines.update { currentOrderLines ->
            val existingOrderLine = currentOrderLines.find { it.snack.id == snack.id }
            if (existingOrderLine != null) {
                currentOrderLines.map {
                    if (it.snack.id == snack.id) it.copy(count = it.count + count) else it
                }
            } else {
                currentOrderLines + OrderLine(snack, count)
            }
        }
    }

    /**
     * Removes a snack entirely from the cart by its ID.
     *
     * @param snackId Unique ID of the snack to remove.
     */
    fun removeSnack(snackId: Long) {
        _orderLines.update { currentOrderLines ->
            currentOrderLines.filter { it.snack.id != snackId }
        }
    }

    /**
     * Updates the item count of a specific snack in the cart.
     *
     * @param snackId Unique ID of the target snack.
     * @param count New desired item quantity.
     */
    fun updateSnackCount(snackId: Long, count: Int) {
        _orderLines.update { currentOrderLines ->
            currentOrderLines.map {
                if (it.snack.id == snackId) it.copy(count = count) else it
            }
        }
    }

    /**
     * Clears all order line items from the current cart.
     */
    fun clearCart() {
        _orderLines.value = emptyList()
    }
}

