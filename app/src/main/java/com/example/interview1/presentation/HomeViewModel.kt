package com.example.interview1.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interview1.core.domain.Result
import com.example.interview1.core.presentation.UiState
import com.example.interview1.data.ApiService
import com.example.interview1.domain.DomainModel
import com.example.interview1.domain.DomainUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val useCase: DomainUseCase, private val api: ApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<UIModel>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<UIModel>>> = _uiState.asStateFlow()


    init {

    }

}


data class UIModel(
    val id: Int,
    val name: String,
)