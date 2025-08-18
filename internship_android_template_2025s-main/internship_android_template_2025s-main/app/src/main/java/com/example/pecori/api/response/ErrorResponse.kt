package com.example.pecori.api.response

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponse(
    val errors: List<Error?>
)

@Serializable
data class Error(
    val code: String,
    val description: String,
)
