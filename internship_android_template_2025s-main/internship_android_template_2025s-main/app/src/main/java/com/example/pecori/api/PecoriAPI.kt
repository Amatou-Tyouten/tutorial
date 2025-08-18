package com.example.pecori.api

import com.example.pecori.api.request.LoginRequest
import com.example.pecori.api.response.LoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface PecoriAPI {
    @POST("login")
    suspend fun login(
        @Body body: LoginRequest,
    ): LoginResponse

    // TODO 記事一覧取得APIの定義を追加する

}
