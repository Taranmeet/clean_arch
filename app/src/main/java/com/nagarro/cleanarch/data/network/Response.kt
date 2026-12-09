package com.nagarro.cleanarch.data.network

sealed class Response<out T> {
    data class Loading(val isLoading: Boolean) : Response<Nothing>()
    data class Error(val error: String) : Response<Nothing>()
    data class Success<T>(val data: T) : Response<T>()
}