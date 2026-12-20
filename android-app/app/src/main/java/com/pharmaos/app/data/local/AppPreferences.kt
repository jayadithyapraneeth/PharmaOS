package com.pharmaos.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.pharmaos.app.data.model.AppEnvironment
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pharmaos_prefs")

class AppPreferences(private val context: Context) {

    companion object {
        private val KEY_ENVIRONMENT = stringPreferencesKey("app_environment")
        private val KEY_BASE_URL = stringPreferencesKey("backend_base_url")
        private val KEY_DEV_BASE_URL = stringPreferencesKey("dev_backend_base_url")
        private val KEY_EXPIRY_THRESHOLD_DAYS = intPreferencesKey("near_expiry_threshold_days")

        const val PRODUCTION_BASE_URL = "https://pharmaosbackend-production.up.railway.app/"
        const val DEFAULT_DEV_BASE_URL = "http://127.0.0.1:8080/"
        const val DEFAULT_BASE_URL = PRODUCTION_BASE_URL
        const val DEFAULT_EXPIRY_THRESHOLD_DAYS = 30
    }

    val environmentFlow: Flow<AppEnvironment> = context.dataStore.data.map { prefs ->
        when (prefs[KEY_ENVIRONMENT]) {
            AppEnvironment.DEV_LIVE.name -> AppEnvironment.DEV_LIVE
            AppEnvironment.PROD_LIVE.name -> AppEnvironment.PROD_LIVE
            @Suppress("DEPRECATION")
            AppEnvironment.LIVE.name -> AppEnvironment.PROD_LIVE
            AppEnvironment.DEMO.name -> AppEnvironment.DEMO
            else -> AppEnvironment.PROD_LIVE
        }
    }

    val devBaseUrlFlow: Flow<String> = context.dataStore.data.map { prefs ->
        val devUrl = prefs[KEY_DEV_BASE_URL] ?: DEFAULT_DEV_BASE_URL
        if (devUrl.endsWith("/")) devUrl else "$devUrl/"
    }

    val baseUrlFlow: Flow<String> = context.dataStore.data.map { prefs ->
        when (prefs[KEY_ENVIRONMENT]) {
            AppEnvironment.DEV_LIVE.name -> {
                val devUrl = prefs[KEY_DEV_BASE_URL] ?: DEFAULT_DEV_BASE_URL
                if (devUrl.endsWith("/")) devUrl else "$devUrl/"
            }
            AppEnvironment.DEMO.name -> DEFAULT_DEV_BASE_URL
            else -> PRODUCTION_BASE_URL
        }
    }

    val nearExpiryThresholdDaysFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[KEY_EXPIRY_THRESHOLD_DAYS] ?: DEFAULT_EXPIRY_THRESHOLD_DAYS
    }

    suspend fun setEnvironment(environment: AppEnvironment) {
        context.dataStore.edit { prefs ->
            prefs[KEY_ENVIRONMENT] = environment.name
            when (environment) {
                AppEnvironment.PROD_LIVE -> {
                    prefs[KEY_BASE_URL] = PRODUCTION_BASE_URL
                }
                AppEnvironment.DEV_LIVE -> {
                    val currentDev = prefs[KEY_DEV_BASE_URL] ?: DEFAULT_DEV_BASE_URL
                    val normalized = if (currentDev.endsWith("/")) currentDev else "$currentDev/"
                    prefs[KEY_BASE_URL] = normalized
                }
                AppEnvironment.DEMO -> {
                    prefs[KEY_BASE_URL] = DEFAULT_DEV_BASE_URL
                }
                else -> {
                    prefs[KEY_BASE_URL] = PRODUCTION_BASE_URL
                }
            }
        }
    }

    suspend fun setDevBaseUrl(url: String) {
        val normalized = if (url.endsWith("/")) url else "$url/"
        context.dataStore.edit { prefs ->
            prefs[KEY_DEV_BASE_URL] = normalized
            if (prefs[KEY_ENVIRONMENT] == AppEnvironment.DEV_LIVE.name) {
                prefs[KEY_BASE_URL] = normalized
            }
        }
    }

    suspend fun setBaseUrl(url: String) {
        setDevBaseUrl(url)
    }

    suspend fun setNearExpiryThresholdDays(days: Int) {
        context.dataStore.edit { it[KEY_EXPIRY_THRESHOLD_DAYS] = days.coerceIn(7, 180) }
    }
}
