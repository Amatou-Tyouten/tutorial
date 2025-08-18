package com.example.pecori.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

internal class AccountDataStoreImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : AccountDataStore {

    override val token = context.dataStore.data.map {
        // ここでPrefixを付与しておく
        "Bearer ${it[PreferenceKeys.TOKEN]}"
    }

    override suspend fun saveAccount(
        userId: String,
        password: String,
        token: String,
    ) {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.ID] = userId
            preferences[PreferenceKeys.PASSWORD] = password
            preferences[PreferenceKeys.TOKEN] = token
        }
    }

    override suspend fun saveToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferenceKeys.TOKEN] = token
        }
    }

    override suspend fun loadUserId(): String = context.dataStore.data.map { value ->
        value[PreferenceKeys.ID]
    }.firstOrNull() ?: ""


    override suspend fun loadPassword(): String = context.dataStore.data.map { value ->
        value[PreferenceKeys.PASSWORD]
    }.firstOrNull() ?: ""

}

object PreferenceKeys {
    val ID = stringPreferencesKey("loginID")
    val PASSWORD = stringPreferencesKey("password")
    val TOKEN = stringPreferencesKey("token")
}
