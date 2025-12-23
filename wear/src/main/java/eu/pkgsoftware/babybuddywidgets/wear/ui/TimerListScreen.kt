package eu.pkgsoftware.babybuddywidgets.wear.ui

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import eu.pkgsoftware.babybuddywidgets.wear.networking.Timer

@Composable
fun TimerListScreen(
    activeTimers: List<Timer>,
    onStartTimer: (String) -> Unit,
    onStopTimer: (Int) -> Unit
) {
    val commonTimerTypes = listOf("Sleep", "Feeding", "Tummy Time")

    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        anchorType = ScalingLazyListAnchorType.ItemStart
    ) {
        item {
            ListHeader {
                Text("Active Timers")
            }
        }
        if (activeTimers.isEmpty()) {
            item {
                Text(
                    text = "No active timers",
                    style = MaterialTheme.typography.body2,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        } else {
            items(activeTimers) { timer ->
                Chip(
                    onClick = { onStopTimer(timer.id) },
                    label = { Text(timer.name ?: "Timer") },
                    secondaryLabel = { Text("Tap to Stop") },
                    colors = ChipDefaults.secondaryChipColors(),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        item {
            ListHeader {
                Text("Start Timer")
            }
        }
        items(commonTimerTypes) { type ->
            Chip(
                onClick = { onStartTimer(type) },
                label = { Text(type) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
