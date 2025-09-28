package com.nithin.movieapp.result

import kotlinx.serialization.Serializable


sealed class RequestState<out T> {
    data object Idle : RequestState<Nothing>()
    data object Loading : RequestState<Nothing>()

    data class Success<out T>(val data: T) : RequestState<T>()

    data class Error(val message: String) : RequestState<Nothing>()

    fun isLoading() = this is Loading
    fun isSuccess() = this is Success

    fun isIdle() = this is Idle

    fun isError() = this is Error
    fun getSuccessData() = (this as Success).data

    fun getSuccessDataOrNull() = if (isSuccess()) getSuccessData() else null
    open fun getErrorMessage(): String = (this as Error).message
}