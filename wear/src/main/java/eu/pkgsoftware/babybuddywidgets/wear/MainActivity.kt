package eu.pkgsoftware.babybuddywidgets.wear

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import eu.pkgsoftware.babybuddywidgets.wear.ui.DashboardScreen
import eu.pkgsoftware.babybuddywidgets.wear.ui.HistoryScreen
import eu.pkgsoftware.babybuddywidgets.wear.ui.LoginPromptScreen
import eu.pkgsoftware.babybuddywidgets.wear.ui.MainViewModel
import eu.pkgsoftware.babybuddywidgets.wear.ui.TimerListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: MainViewModel = viewModel()
            val state by viewModel.state.collectAsState()
            val navController = rememberSwipeDismissableNavController()

            if (!state.isLoggedIn) {
                LoginPromptScreen()
            } else {
                SwipeDismissableNavHost(
                    navController = navController,
                    startDestination = "dashboard"
                ) {
                    composable("dashboard") {
                        DashboardScreen(
                            lastSleep = state.lastSleep,
                            lastFeed = state.lastFeed,
                            lastChange = state.lastChange,
                            onHistoryClick = { navController.navigate("history") },
                            onTimersClick = { navController.navigate("timers") }
                        )
                    }
                    composable("timers") {
                        TimerListScreen(
                            activeTimers = state.activeTimers,
                            onStartTimer = { viewModel.startTimer(it) },
                            onStopTimer = { viewModel.stopTimer(it) }
                        )
                    }
                    composable("history") {
                        HistoryScreen(history = state.history)
                    }
                }
            }
        }
    }
}
