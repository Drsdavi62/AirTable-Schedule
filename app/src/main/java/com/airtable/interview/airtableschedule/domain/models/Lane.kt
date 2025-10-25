package com.airtable.interview.airtableschedule.domain.models

import androidx.compose.runtime.snapshots.toInt
import java.util.Date

data class Lane(
    val events: MutableList<Event> = mutableListOf()
)