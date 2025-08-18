package com.example.pecori.api

import com.example.pecori.api.response.ErrorResponse

/**
 * APIの通信ステータスを扱いやすい形にするsealedClass
 */
sealed class ApiResult<out T> {
    data class Success<T>(val value: T) : ApiResult<T>()

    data class ResponseError(val errorResponse: ErrorResponse, val httpStatusCode: Int) :
        ApiResult<Nothing>()

    data class BadRequest(val errorResponse: ErrorResponse) : ApiResult<Nothing>()

    data object SessionTimeOutError : ApiResult<Nothing>()

    data object PayloadTooLargeError : ApiResult<Nothing>()

    data object InternalServerError : ApiResult<Nothing>()

    data object NetworkError : ApiResult<Nothing>()

    data object UnExpectedError : ApiResult<Nothing>()
}