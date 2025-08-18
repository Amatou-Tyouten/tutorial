package com.example.pecori.datastore

import kotlinx.coroutines.flow.Flow

interface AccountDataStore {
    val token: Flow<String?>

    suspend fun saveAccount(
        userId: String,
        password: String,
        token: String,
    )

    suspend fun saveToken(token: String)

    suspend fun loadUserId(): String

    suspend fun loadPassword(): String
}
