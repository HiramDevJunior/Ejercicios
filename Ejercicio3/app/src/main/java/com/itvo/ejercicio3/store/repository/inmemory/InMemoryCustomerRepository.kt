package com.itvo.ejercicio3.store.repository.inmemory

import com.itvo.ejercicio3.store.model.Customer
import com.itvo.ejercicio3.store.repository.CustomerRepository

class InMemoryCustomerRepository : CustomerRepository {
    private val customers = mutableMapOf<String, Customer>()

    override fun add(customer: Customer) {
        customers[customer.id] = customer
    }

    override fun getById(id: String): Customer? = customers[id]

    override fun getAll(): List<Customer> = customers.values.toList()

    override fun update(customer: Customer) {
        customers[customer.id] = customer
    }
}
