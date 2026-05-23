package com.example.campusconnect.core.result

sealed interface ResultState<out T> {
    data object Idle : ResultState<Nothing>
    data object Loading : ResultState<Nothing>
    data class Success<T>(val data: T) : ResultState<T>
    data class Empty(val message: String = "Nothing here yet") : ResultState<Nothing>
    data class Error(val message: String, val throwable: Throwable? = null) : ResultState<Nothing>
}

sealed interface UiMessage {
    data class Snack(val value: String) : UiMessage
    data class Dialog(val title: String, val body: String) : UiMessage
}
