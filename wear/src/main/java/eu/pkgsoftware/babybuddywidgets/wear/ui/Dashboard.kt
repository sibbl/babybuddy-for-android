package eu.pkgsoftware.babybuddywidgets.wear.ui

import android.text.format.DateUtils
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import eu.pkgsoftware.babybuddywidgets.wear.networking.TimeEntry
import java.util.Date

@Composable
fun DashboardScreen(
    lastSleep: TimeEntry?,
    lastFeed: TimeEntry?,
    lastChange: TimeEntry?,
    onHistoryClick: () -> Unit,
    onTimersClick: () -> Unit
) {
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        anchorType = ScalingLazyListAnchorType.ItemStart
    ) {
        item {
            ListHeader {
                Text(text = "Dashboard")
            }
        }
        item {
            ActionSummaryCard("Sleep", lastSleep)
        }
        item {
            ActionSummaryCard("Feed", lastFeed)
        }
        item {
            ActionSummaryCard("Diaper", lastChange)
        }
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
        item {
            Chip(
                onClick = onHistoryClick,
                label = { Text("History") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Chip(
                onClick = onTimersClick,
                label = { Text("Timers") },
                secondaryLabel = { Text("Start/Stop actions") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ActionSummaryCard(title: String, entry: TimeEntry?) {
    Card(
        onClick = {},
        enabled = false, // Just informational for now
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Text(text = title, style = MaterialTheme.typography.caption1)
            if (entry != null) {
                val timeAgo = DateUtils.getRelativeTimeSpanString(
                    entry.end?.time ?: entry.start.time,
                    System.currentTimeMillis(),
                    DateUtils.MINUTE_IN_MILLIS
                )
                Text(text = timeAgo.toString(), style = MaterialTheme.typography.body2)
            } else {
                Text(text = "No data", style = MaterialTheme.typography.body2)
            }
        }
    }
}
