package com.example.interview1.presentation.post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interview1.core.presentation.UiState
import com.example.interview1.core.presentation.toUiState
import com.example.interview1.domain.post.CreatePostUseCase
import com.example.interview1.domain.post.Post
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreatePostViewModel @Inject constructor(
    private val createPost: CreatePostUseCase
) : ViewModel() {

    // null = idle (nothing submitted yet), unlike GET screens that start in Loading
    private val _state = MutableStateFlow<UiState<Post>?>(null)
    val state: StateFlow<UiState<Post>?> = _state.asStateFlow()

    fun submit(title: String, body: String) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            _state.value = createPost(title, body, userId = 1).toUiState()
        }
    }
}
