package com.example.structure.utils

import android.util.Log
import org.json.JSONObject
import retrofit2.Response

suspend fun <T> handleResponse(apiCall: suspend () -> Response<T?>): NetworkResult<T> {
    return try {
        val response = apiCall()
        if (response.isSuccessful) {
            val body = response.body()
            return if (body != null) NetworkResult.Success(body)
            else NetworkResult.Error("Response body is null")
        } else {
            val errorString = response.errorBody()?.string()
            val errorMessage = try {
                if (!errorString.isNullOrEmpty()) {
                    val jsonObj = JSONObject(errorString)
                    val messageField = jsonObj.opt("message")
                    when (messageField) {
                        is String -> messageField
                        is JSONObject -> {
                            if (messageField.has("errorMessages")) {
                                val errors = messageField.getJSONArray("errorMessages")
                                (0 until errors.length()).joinToString(", ") { i ->
                                    val e = errors.getJSONObject(i)
                                    val msg = e.optString("message", "Unknown error")
                                    msg.toString()
                                }
                            } else messageField.toString()
                        }

                        else -> jsonObj.optString("message", "Unknown error occurred")
                    }
                } else "Unknown error occurred"
            } catch (e: Exception) {
                Log.e("TAG", "From AuthRepo: Error parsing error message", e)
                errorString ?: response.message() ?: "Unknown error occurred"
            }
            NetworkResult.Error(errorMessage)
        }
    } catch (e: Exception) {
        val message = when (e) {
            is java.net.UnknownHostException -> "No internet connection. Please check your connection."
            is java.net.SocketTimeoutException -> "Request timed out. Try again later."
            is retrofit2.HttpException -> "Server error: ${e.code()}"
            else -> e.localizedMessage ?: "An unexpected error occurred"
        }
        NetworkResult.Error(message)
    }
}