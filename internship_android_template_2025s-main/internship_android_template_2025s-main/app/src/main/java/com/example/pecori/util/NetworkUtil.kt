package com.example.pecori.util

import com.example.pecori.api.ApiResult
import com.example.pecori.api.response.ErrorResponse
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.serialization.json.Json
import retrofit2.HttpException

/**
 * API実行時にステータスコードごとにApiResultでラップする
 */
fun <T> callApiWithFlow(call: suspend () -> T): Flow<ApiResult<T>> = flow {
    val result = try {
        val response = call()
        ApiResult.Success(response)
    } catch (e: HttpException) {
        when (e.code()) {
            400 -> ApiResult.BadRequest(parseAPIErrorResponse(e))
            401 -> ApiResult.SessionTimeOutError
            413 -> ApiResult.PayloadTooLargeError
            500 -> ApiResult.InternalServerError
            else -> parseAPIResponseErrorOrUnExpectedError(e)
        }
    } catch (e: IOException) {
        ApiResult.NetworkError
    } catch (e: Exception) {
        ApiResult.UnExpectedError
    }
    emit(result)
}.flowOn(Dispatchers.IO)

private fun parseAPIErrorResponse(e: HttpException): ErrorResponse {
    val errorResponseString = requireNotNull(e.response()?.errorBody()?.string())
    return Json.decodeFromString(
        ErrorResponse.serializer(),
        errorResponseString
    )
}

private fun <T> parseAPIResponseErrorOrUnExpectedError(e: HttpException): ApiResult<T> {
    return try {
        val errorResponseString = requireNotNull(e.response()?.errorBody()?.string())
        val errorResponse = Json.decodeFromString(
            ErrorResponse.serializer(),
            errorResponseString
        )
        ApiResult.ResponseError(errorResponse, e.code())
    } catch (e: Exception) {
        ApiResult.UnExpectedError
    }
}