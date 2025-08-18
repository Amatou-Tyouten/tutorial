package com.example.pecori.repository

import com.example.pecori.api.ApiResult
import com.example.pecori.api.response.LoginResponse
import kotlinx.coroutines.flow.Flow

interface AccountRepository {

    /**
     * ログインAPIの実行
     *
     * @param loginId
     * @param password
     * @return Flow<ApiResult<LoginResponse>>
     */
    suspend fun login(
        loginId: String,
        password: String,
    ): Flow<ApiResult<LoginResponse>>

    /**
     * ログイン成功したアカウント情報をローカルに保存する
     */
    suspend fun saveAccount(userId: String, password: String, token: String)

    /**
     * トークンをローカルに保存する
     */
    suspend fun saveToken(token: String)

    /**
     * ローカルに保存されているIDを読み込む
     */
    suspend fun fetchUserId(): String

    /**
     * ローカルに保存されているパスワードを読み込む
     */
    suspend fun fetchPassword(): String
}
