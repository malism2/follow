package com.malism.widget.utils

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

class LocalStore {
    private val dataStore: DataStore<Preferences> = createDataStore()

    suspend fun remove(vararg keys: String) {
        dataStore.edit { prefs ->
            keys.forEach { k ->
                prefs.remove(stringPreferencesKey(k))
            }
        }
    }

    suspend fun getString(key: String, defaultValue: String): String {
        val k = stringPreferencesKey(key)
        return dataStore.data.map { prefs -> prefs[k] ?: defaultValue }.first()
    }
    suspend fun setString(key: String, value: String) {
        val k = stringPreferencesKey(key)
        dataStore.edit { prefs ->
            prefs[k] = value
        }
    }

    suspend fun getInt(key: String, defaultValue: Int): Int {
        val k = intPreferencesKey(key)
        return dataStore.data.map { prefs -> prefs[k] ?: defaultValue }.first()
    }
    suspend fun setInt(key: String, value: Int) {
        val k = intPreferencesKey(key)
        dataStore.edit { prefs ->
            prefs[k] = value
        }
    }

    suspend fun getBoolean(key: String, defaultValue: Boolean): Boolean {
        val k = booleanPreferencesKey(key)
        return dataStore.data.map { prefs -> prefs[k] ?: defaultValue }.first()
    }

    suspend fun setBoolean(key: String, value: Boolean) {
        val k = booleanPreferencesKey(key)
        dataStore.edit { prefs ->
            prefs[k] = value
        }
    }

    suspend fun getFloat(key: String, defaultValue: Float): Float {
        val k = floatPreferencesKey(key)
        return dataStore.data.map { prefs -> prefs[k] ?: defaultValue }.first()
    }
    suspend fun setFloat(key: String, value: Float) {
        val k = floatPreferencesKey(key)
        dataStore.edit { prefs ->
            prefs[k] = value
        }
    }

    suspend fun getLong(key: String, defaultValue: Long): Long {
        val k = longPreferencesKey(key)
        return dataStore.data.map { prefs -> prefs[k] ?: defaultValue }.first()
    }
    suspend fun setLong(key: String, value: Long) {
        val k = longPreferencesKey(key)
        dataStore.edit { prefs ->
            prefs[k] = value
        }
    }

    fun createDataStore(): DataStore<Preferences> =
        PreferenceDataStoreFactory.createWithPath(
            produceFile = { "${getDataDir()}/dice.preferences_pb".toPath() }
        )

    companion object {
        val instance: LocalStore by lazy { LocalStore() }
    }
}

