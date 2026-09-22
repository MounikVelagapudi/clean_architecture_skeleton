package com.example.interview1.core.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interview1.core.domain.Result
import com.example.interview1.core.domain.AppError
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Holds a single [UiState]. Subclasses call [load] with a suspend block returning a domain Result.
 * Don't call [load] from this class's init: subclass dependencies aren't ready yet.
 */
abstract class BaseViewModel<T> : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<T>>(UiState.Loading)
    val uiState: StateFlow<UiState<T>> = _uiState.asStateFlow()

    protected fun load(block: suspend () -> Result<T, AppError>) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            _uiState.value = block().toUiState()
        }
    }
}
