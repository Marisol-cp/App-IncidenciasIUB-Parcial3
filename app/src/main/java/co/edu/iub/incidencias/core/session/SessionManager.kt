package co.edu.iub.incidencias.core.session

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "session")

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val tokenKey = stringPreferencesKey("access_token")

    val tokenFlow: Flow<String?> = context.dataStore.data.map { prefs -> prefs[tokenKey] }

    suspend fun saveToken(token: String) {
        context.dataStore.edit { it[tokenKey] = token }
        cachedToken = token
    }

    suspend fun clear() {
        context.dataStore.edit { it.remove(tokenKey) }
        cachedToken = null
    }

    // Lectura sincrónica simple para el interceptor (se mantiene en memoria tras login).
    @Volatile
    var cachedToken: String? = null
        private set

    fun updateCache(token: String?) {
        cachedToken = token
    }

    suspend fun loadToken(): String? {
        val token = context.dataStore.data.map { prefs -> prefs[tokenKey] }.first()
        cachedToken = token
        return token
    }
}
