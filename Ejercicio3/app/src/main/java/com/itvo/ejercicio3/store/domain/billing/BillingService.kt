package com.itvo.ejercicio3.store.domain.billing

import com.itvo.ejercicio3.store.domain.tax.TaxCalculator
import com.itvo.ejercicio3.store.model.OrderItem

class BillingService(
    private val taxCalculator: TaxCalculator
) {
    fun subtotal(items: List<OrderItem>): Double = items.sumOf { it.lineTotal }

    fun tax(subtotal: Double): Double = taxCalculator.taxFor(subtotal)

    fun total(subtotal: Double, tax: Double): Double = subtotal + tax
}
