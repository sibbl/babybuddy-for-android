package eu.pkgsoftware.babybuddywidgets.wear.ui

import android.text.format.DateUtils
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import eu.pkgsoftware.babybuddywidgets.wear.networking.TimeEntry

@Composable
fun HistoryScreen(
    history: List<TimeEntry>
) {
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        anchorType = ScalingLazyListAnchorType.ItemStart
    ) {
        item {
            ListHeader {
                Text("Recent Activity")
            }
        }
        if (history.isEmpty()) {
            item {
                Text("No recent history")
            }
        } else {
            items(history) { entry ->
                Card(
                    onClick = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        // TODO: Add type to TimeEntry or fetch differently to know the type here
                        // For now we just show start/end
                        Text("Event", style = MaterialTheme.typography.caption1)
                        val timeAgo = DateUtils.getRelativeTimeSpanString(
                            entry.start.time,
                            System.currentTimeMillis(),
                            DateUtils.MINUTE_IN_MILLIS
                        )
                        Text(timeAgo.toString(), style = MaterialTheme.typography.body2)
                    }
                }
            }
        }
    }
}
