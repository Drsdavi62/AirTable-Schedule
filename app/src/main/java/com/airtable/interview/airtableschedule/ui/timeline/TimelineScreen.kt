package com.airtable.interview.airtableschedule.ui.timeline

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.airtable.interview.airtableschedule.domain.models.Event
import com.airtable.interview.airtableschedule.domain.models.Lane
import com.airtable.interview.airtableschedule.domain.MILLISECONDS_IN_DAY
import com.airtable.interview.airtableschedule.ui.timeline.dateAxis.DateAxis
import com.airtable.interview.airtableschedule.ui.timeline.eventView.EventView
import com.airtable.interview.airtableschedule.ui.timeline.header.TimelineHeader
import java.util.Date

/**
 * A screen that displays a timeline of events.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(
    viewModel: TimelineViewModel = viewModel(),
    modifier: Modifier = Modifier
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AirTable Schedule Timeline") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        if (uiState.allEvents.isEmpty()) {
            // Empty state
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No events to display",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            // Timeline content
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Timeline header with date range
                TimelineHeader(
                    modifier = Modifier.padding(16.dp),
                    uiState.allEvents
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Scrollable timeline lanes
                TimelineLanes(
                    lanes = uiState.lanes,
                    allEvents = uiState.allEvents,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun TimelineLanes(
    lanes: List<Lane>,
    allEvents: List<Event>,
    modifier: Modifier = Modifier
) {
    val horizontalScrollState = rememberScrollState()
    val verticalScrollState = rememberScrollState()

    // Calculate timeline bounds
    val timelineStart = allEvents.minOfOrNull { it.startDate }
    val timelineEnd = allEvents.maxOfOrNull { it.endDate }

    Column(
        modifier = modifier
            .padding(horizontal = 4.dp)
            .horizontalScroll(horizontalScrollState)
            .fillMaxSize()
    ) {
        // Date axis at the top
        if (timelineStart == null || timelineEnd == null) {
            Text(
                text = "No timeline data available",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            return@Column
        }

        DateAxis(timelineStart, timelineEnd)

        //Render each lane
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(verticalScrollState)
        ) {
            lanes.forEachIndexed { index, lane ->
                TimelineView(
                    laneNumber = index,
                    lane = lane,
                    startDate = timelineStart,
                    modifier = Modifier.width(IntrinsicSize.Max)
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun TimelineView(
    laneNumber: Int,
    lane: Lane,
    startDate: Date,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(
                color = if (laneNumber % 2 == 0)
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                else
                    MaterialTheme.colorScheme.surface
            )
    ) {
        Row(
            modifier = Modifier,
            verticalAlignment = Alignment.CenterVertically
        ) {
            lane.events.forEachIndexed { index, event ->
                val previousEvent = if (index == 0) null else lane.events[index - 1]

                EventView(
                    event = event,
                    previousEndDate = previousEvent?.endDate
                        ?: Date(startDate.time - MILLISECONDS_IN_DAY),
                    modifier = Modifier.fillMaxHeight()
                )
            }
        }
    }
}
