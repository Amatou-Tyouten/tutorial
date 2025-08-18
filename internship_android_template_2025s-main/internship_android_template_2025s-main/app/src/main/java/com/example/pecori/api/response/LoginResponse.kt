package com.example.pecori.api.response

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val token: String,
)
