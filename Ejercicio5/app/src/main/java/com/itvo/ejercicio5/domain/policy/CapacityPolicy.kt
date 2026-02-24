package com.itvo.ejercicio5.domain.policy

import com.itvo.ejercicio5.events.model.Activity

interface CapacityPolicy {
    fun hasCapacity(activity: Activity, currentRegistrations: Int): Boolean
}
