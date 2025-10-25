package com.airtable.interview.airtableschedule.domain.usecases

import com.airtable.interview.airtableschedule.data.repositories.EventDataRepositoryImpl
import com.airtable.interview.airtableschedule.domain.assignLanes
import com.airtable.interview.airtableschedule.domain.repositories.EventDataRepository
import com.airtable.interview.airtableschedule.ui.timeline.TimelineUiState
import kotlinx.coroutines.flow.map

class GetTimelineItemsUsecase(
    val repository: EventDataRepository = EventDataRepositoryImpl()
) {
    operator fun invoke() =
        repository.getTimelineItems()
            .map {
                TimelineUiState(
                    assignLanes(it),
                    allEvents = it.sortedBy { event -> event.startDate }
                )
            }
}