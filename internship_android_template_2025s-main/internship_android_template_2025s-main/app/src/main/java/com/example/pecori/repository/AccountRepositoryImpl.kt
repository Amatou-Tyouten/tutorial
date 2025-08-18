package com.example.pecori.repository

import com.example.pecori.api.ApiResult
import com.example.pecori.api.PecoriAPI
import com.example.pecori.api.request.LoginRequest
import com.example.pecori.api.response.LoginResponse
import com.example.pecori.datastore.AccountDataStore
import com.example.pecori.util.callApiWithFlow
import kotlinx.coroutines.flow.Flow

class AccountRepositoryImpl(
    private val api: PecoriAPI,
    private val dataStore: AccountDataStore,
) : AccountRepository {

    override suspend fun login(
        loginId: String,
        password: String,
    ): Flow<ApiResult<LoginResponse>> = callApiWithFlow {
        val request = LoginRequest(loginId = loginId, password = password)
        api.login(request)
    }

    override suspend fun saveAccount(userId: String, password: String, token: String) {
        dataStore.saveAccount(userId = userId, password = password, token = token)
    }

    override suspend fun saveToken(token: String) {
        dataStore.saveToken(token = token)
    }

    override suspend fun fetchUserId(): String = dataStore.loadUserId()


    override suspend fun fetchPassword(): String = dataStore.loadPassword()


}
