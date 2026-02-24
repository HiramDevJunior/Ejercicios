package com.itvo.ejercicio5.domain.policy

import com.itvo.ejercicio5.events.model.Activity

interface OverlapPolicy {
    fun overlaps(a: Activity, b: Activity): Boolean
}
