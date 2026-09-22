package com.example.interview1.core.presentation

import com.example.interview1.core.domain.Result
import com.example.interview1.core.domain.AppError
import com.example.interview1.core.domain.fold

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<out T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

/** Maps a domain [Result] to [UiState]. Empty collections become [UiState.Empty]. */
fun <T> Result<T, AppError>.toUiState(
    isEmpty: (T) -> Boolean = { (it as? Collection<*>)?.isEmpty() == true }
): UiState<T> = fold(
    onSuccess = { UiState.Success(it) },
    onError = { UiState.Error(it.toUserMessage()) },
    onFailure = { UiState.Error(it.toUserMessage()) }
)
