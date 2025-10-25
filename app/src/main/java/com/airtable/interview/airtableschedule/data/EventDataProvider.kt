package com.airtable.interview.airtableschedule.data

import com.airtable.interview.airtableschedule.domain.models.Event
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

interface EventDataProvider {
    fun getTimelineItems(): Flow<List<Event>>
}

class EventDataProviderImpl() : EventDataProvider {
    override fun getTimelineItems(): Flow<List<Event>> {
        return flowOf(SampleTimelineItems.timelineItems)
    }
}