package com.airtable.interview.airtableschedule.domain.models

import com.airtable.interview.airtableschedule.domain.daysBetween
import java.util.Date

data class Event(
    val id: Int, val startDate: Date, val endDate: Date, val name: String
) {
    val duration: Int
        get() {
            return daysBetween(startDate, endDate).toInt() + 1 // +1 to include both start and end days
        }
}

fun Event.distanceFrom(otherDate: Date): Int {
    return (daysBetween(otherDate, startDate).toInt() - 1)
}