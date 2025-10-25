package com.airtable.interview.airtableschedule.ui.timeline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.airtable.interview.airtableschedule.domain.usecases.GetTimelineItemsUsecase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

/**
 * ViewModel responsible for managing the state of the timeline screen.
 */
class TimelineViewModel(
    getTimelineItemsUsecase: GetTimelineItemsUsecase = GetTimelineItemsUsecase()
) : ViewModel() {
    val uiState: StateFlow<TimelineUiState> = getTimelineItemsUsecase()
        .stateIn(
            viewModelScope,
            initialValue = TimelineUiState(),
            started = SharingStarted.WhileSubscribed()
        )
}
