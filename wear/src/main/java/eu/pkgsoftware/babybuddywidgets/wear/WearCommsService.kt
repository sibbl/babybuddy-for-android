package eu.pkgsoftware.babybuddywidgets.wear

import com.google.android.gms.wearable.DataEvent
import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.DataMapItem
import com.google.android.gms.wearable.WearableListenerService
import eu.pkgsoftware.babybuddywidgets.wear.data.SettingsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class WearCommsService : WearableListenerService() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private lateinit var settingsRepository: SettingsRepository

    override fun onCreate() {
        super.onCreate()
        settingsRepository = SettingsRepository(this)
    }

    override fun onDataChanged(dataEvents: DataEventBuffer) {
        dataEvents.forEach { event ->
            if (event.type == DataEvent.TYPE_CHANGED) {
                val path = event.dataItem.uri.path
                if (path == "/babybuddy_config") {
                    val dataMap = DataMapItem.fromDataItem(event.dataItem).dataMap
                    val serverUrl = dataMap.getString("serverUrl")
                    val appToken = dataMap.getString("appToken")
                    val selectedChildSlug = dataMap.getString("selectedChildSlug")

                    if (serverUrl != null && appToken != null) {
                        scope.launch {
                            settingsRepository.updateSettings(serverUrl, appToken, selectedChildSlug)
                        }
                    }
                }
            }
        }
    }
}
