package com.myapp.jetsnack.ui.utils

import java.math.BigDecimal
import java.text.NumberFormat

/**
 * Utility function to format a raw price integer (in cents) as a locale-aware currency string.
 *
 * @param price Price amount in cents (e.g. 299 becomes "$2.99").
 * @return Formatted currency string according to default locale format rules.
 */
fun formatPrice(price: Long): String {
    return NumberFormat.getCurrencyInstance().format(
        BigDecimal(price).movePointLeft(2),
    )
}

