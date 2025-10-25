package com.airtable.interview.airtableschedule.domain

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.airtable.interview.airtableschedule.domain.models.Event
import com.airtable.interview.airtableschedule.domain.models.Lane
import com.airtable.interview.airtableschedule.ui.timeline.UIConstants.DAY_WIDTH_DP
import java.util.Date

// Time conversion constants
const val MILLISECONDS_IN_SECOND = 1000L
const val SECONDS_IN_MINUTE = 60L
const val MINUTES_IN_HOUR = 60L
const val HOURS_IN_DAY = 24L
const val MILLISECONDS_IN_DAY = MILLISECONDS_IN_SECOND * SECONDS_IN_MINUTE * MINUTES_IN_HOUR * HOURS_IN_DAY // 86,400,000

/**
 * Takes a list of [com.airtable.interview.airtableschedule.domain.models.Event]s and assigns them to lanes based on start/end dates.
 */
fun assignLanes(events: List<Event>): List<Lane> {
    val lanes = mutableListOf<Lane>()

    // Go through the list of events sorted by start date
    events.sortedBy { event -> event.startDate }
        .forEach { event ->
            // Attempt to assign the event to an existing lane
            val availableLane = lanes.find { lane ->
                lane.events.last().endDate < event.startDate
            }

            if (availableLane != null) {
                availableLane.events.add(event)
            } else {
                // Create a new lane if there are currently no free lanes to assign the event
                lanes.add(Lane(mutableListOf(event)))
            }
        }
    return lanes
}

fun daysBetween(startDate: Date, endDate: Date): Long {
    val diff = endDate.time - startDate.time
    return (diff / MILLISECONDS_IN_DAY)
}

fun Int.toDaysWidth(): Dp {
    return (this * DAY_WIDTH_DP).dp
}
