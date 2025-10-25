package com.airtable.interview.airtableschedule.ui.timeline.dateAxis

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airtable.interview.airtableschedule.domain.MILLISECONDS_IN_DAY
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val DAY_MARKER_INTERVAL_DAYS = 5

@Composable
fun DateAxis(startDate: Date, endDate: Date) {
    val dateFormat = SimpleDateFormat("MMM dd", Locale.getDefault())
    val totalDays = ((endDate.time - startDate.time) / (1000 * 60 * 60 * 24)) + 1
    val numMarkers = totalDays / DAY_MARKER_INTERVAL_DAYS - 1

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
    ) {
        // Place date markers
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            for (i in 0..numMarkers) {
                val startMarkerDate =
                    Date(startDate.time + i * DAY_MARKER_INTERVAL_DAYS * MILLISECONDS_IN_DAY).coerceAtMost(
                        endDate
                    )
                val endMarkerDate =
                    Date(startMarkerDate.time + (DAY_MARKER_INTERVAL_DAYS - 1) * MILLISECONDS_IN_DAY).coerceAtMost(
                        endDate
                    )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .width(150.dp)
                        .border(1.dp, MaterialTheme.colorScheme.onSurface)
                ) {
                    Text(
                        text = "${dateFormat.format(startMarkerDate)} - ${
                            dateFormat.format(
                                endMarkerDate
                            )
                        }",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}