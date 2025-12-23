package eu.pkgsoftware.babybuddywidgets

import android.content.Context
import com.google.android.gms.tasks.Tasks
import com.google.android.gms.wearable.PutDataMapRequest
import com.google.android.gms.wearable.Wearable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object WearSyncService {
    private const val CONFIG_PATH = "/babybuddy_config"

    fun syncConfig(context: Context, serverUrl: String, appToken: String, selectedChildSlug: String?) {
        val dataClient = Wearable.getDataClient(context)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val putDataMapReq = PutDataMapRequest.create(CONFIG_PATH)
                val dataMap = putDataMapReq.dataMap
                dataMap.putString("serverUrl", serverUrl)
                dataMap.putString("appToken", appToken)
                if (selectedChildSlug != null) {
                    dataMap.putString("selectedChildSlug", selectedChildSlug)
                }
                dataMap.putLong("timestamp", System.currentTimeMillis()) // Force update

                val putDataReq = putDataMapReq.asPutDataRequest()
                putDataReq.setUrgent()

                Tasks.await(dataClient.putDataItem(putDataReq))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
