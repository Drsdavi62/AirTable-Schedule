package com.airtable.interview.airtableschedule.ui.timeline

import com.airtable.interview.airtableschedule.domain.models.Event
import com.airtable.interview.airtableschedule.domain.models.Lane

/**
 * UI state for the timeline screen.
 */
data class TimelineUiState(
    val lanes: List<Lane> = emptyList(),
    val allEvents: List<Event> = emptyList()
)
