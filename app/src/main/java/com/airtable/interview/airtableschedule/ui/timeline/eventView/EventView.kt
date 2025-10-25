package com.airtable.interview.airtableschedule.ui.timeline.eventView

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airtable.interview.airtableschedule.domain.models.Event
import com.airtable.interview.airtableschedule.domain.models.distanceFrom
import com.airtable.interview.airtableschedule.domain.toDaysWidth
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.abs


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventView(
    event: Event,
    previousEndDate: Date,
    modifier: Modifier = Modifier
) {
    val colors = listOf(
        Color(0xFF6200EE),  // Purple 500 (Primary)
        Color(0xFF3700B3),  // Purple 700 (Primary Variant)
        Color(0xFF03DAC5),  // Teal 200 (Secondary)
        Color(0xFF018786),  // Teal 700 (Secondary Variant)
        Color(0xFFBB86FC),  // Purple 200 (Light)
        Color(0xFF9C27B0),  // Purple Accent
        Color(0xFF00BCD4),  // Cyan
        Color(0xFF009688)   // Teal
    )

    // Use event id hash to consistently assign colors
    val color = colors[abs(event.id.hashCode()) % colors.size]
    val dateFormat = SimpleDateFormat("MMM dd", Locale.getDefault())

    Card(
        modifier = modifier
            .padding(
                top = 8.dp,
                bottom = 8.dp,
                start = event.distanceFrom(previousEndDate).toDaysWidth().coerceAtLeast(0.dp),
            )
            .width(event.duration.toDaysWidth()),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        val tooltipState = rememberTooltipState()
        val scope = rememberCoroutineScope()


        TooltipBox(
            state = tooltipState,
            tooltip = {
                Text(
                    text = "${event.name}\n${dateFormat.format(event.startDate)} - ${
                        dateFormat.format(
                            event.endDate
                        )
                    }",
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.onSurface)
                        .padding(8.dp),
                    color = MaterialTheme.colorScheme.surface,
                    fontSize = 12.sp
                )
            },
            positionProvider = TooltipDefaults.rememberRichTooltipPositionProvider(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable {
                        scope.launch {
                            tooltipState.show()
                        }
                    }
                    .padding(4.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = event.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${dateFormat.format(event.startDate)} - ${dateFormat.format(event.endDate)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${event.duration} days",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 9.sp
                )
            }
        }
    }
}