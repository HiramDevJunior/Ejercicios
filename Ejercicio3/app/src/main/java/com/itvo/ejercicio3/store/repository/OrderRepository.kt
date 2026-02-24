package com.itvo.ejercicio3.store.repository

import com.itvo.ejercicio3.store.model.Order

interface OrderRepository {
    fun add(order: Order)
    fun getById(id: String): Order?
    fun getAll(): List<Order>
}
