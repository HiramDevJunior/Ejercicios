package com.itvo.ejercicio5.events.repository

import com.itvo.ejercicio5.events.model.Attendee

interface AttendeeRepository {
    fun add(attendee: Attendee)
    fun getByEmail(email: String): Attendee?
    fun getAll(): List<Attendee>
}
