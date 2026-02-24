package com.itvo.ejercicio5.events.model

data class Activity(
    val id: String,
    val eventId: String,
    val name: String,
    val speaker: String,
    val startMinute: Int,
    val endMinute: Int,  // <--- AGREGA ESTA LÍNEA
    val capacity: Int
) {
    init {
        require(capacity >= 1) { "capacity debe ser >= 1" }
        require(endMinute > startMinute) { "La hora de fin debe ser después del inicio" } // Tip de SOLID: ¡Valida siempre!
    }
}