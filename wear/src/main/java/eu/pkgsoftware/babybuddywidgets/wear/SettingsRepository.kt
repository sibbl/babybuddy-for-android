package eu.pkgsoftware.babybuddywidgets.wear.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {
    companion object {
        val SERVER_URL = stringPreferencesKey("server_url")
        val APP_TOKEN = stringPreferencesKey("app_token")
        val SELECTED_CHILD_SLUG = stringPreferencesKey("selected_child_slug")
    }

    val serverUrl: Flow<String?> = context.dataStore.data.map { it[SERVER_URL] }
    val appToken: Flow<String?> = context.dataStore.data.map { it[APP_TOKEN] }
    val selectedChildSlug: Flow<String?> = context.dataStore.data.map { it[SELECTED_CHILD_SLUG] }

    suspend fun updateSettings(url: String, token: String, childSlug: String?) {
        context.dataStore.edit { preferences ->
            preferences[SERVER_URL] = url
            preferences[APP_TOKEN] = token
            if (childSlug != null) {
                preferences[SELECTED_CHILD_SLUG] = childSlug
            } else {
                preferences.remove(SELECTED_CHILD_SLUG)
            }
        }
    }
}
