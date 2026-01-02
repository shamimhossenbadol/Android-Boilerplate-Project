package com.example.structure.utils

sealed class NetworkResult<out T> {
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error<out T>(val message: String?, val data: T? = null) : NetworkResult<T>()
}