package com.itvo.ejercicio5.events.repository.inmemory

import com.itvo.ejercicio5.events.model.Event
import com.itvo.ejercicio5.events.repository.EventRepository

class InMemoryEventRepository : EventRepository {
    private val data = mutableMapOf<String, Event>()

    override fun add(event: Event) {
        data[event.id] = event
    }

    override fun getById(id: String): Event? = data[id]

    override fun getAll(): List<Event> = data.values.toList()
}
