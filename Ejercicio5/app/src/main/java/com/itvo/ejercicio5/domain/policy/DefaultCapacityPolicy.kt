package com.itvo.ejercicio5.domain.policy

import com.itvo.ejercicio5.events.model.Activity

class DefaultCapacityPolicy : CapacityPolicy {
    override fun hasCapacity(activity: Activity, currentRegistrations: Int): Boolean {
        return currentRegistrations < activity.capacity
    }
}
