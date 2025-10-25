package com.airtable.interview.airtableschedule.data.repositories

import com.airtable.interview.airtableschedule.data.EventDataProvider
import com.airtable.interview.airtableschedule.data.EventDataProviderImpl
import com.airtable.interview.airtableschedule.domain.models.Event
import com.airtable.interview.airtableschedule.domain.repositories.EventDataRepository
import kotlinx.coroutines.flow.Flow

class EventDataRepositoryImpl(
    private val provider: EventDataProvider = EventDataProviderImpl()
) : EventDataRepository {

    override fun getTimelineItems(): Flow<List<Event>> {
        return provider.getTimelineItems()
    }
}