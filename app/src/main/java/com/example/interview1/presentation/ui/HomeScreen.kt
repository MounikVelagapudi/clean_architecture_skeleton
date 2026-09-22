package com.example.interview1.presentation.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.interview1.core.presentation.UiState
import com.example.interview1.presentation.HomeViewModel
import com.example.interview1.presentation.UIModel

@Composable
fun HomeScreen(
    onItemClick: (Int) -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    when (val s = state) {
        is UiState.Loading -> Text("Loading")
        is UiState.Success -> { HomeCompose(s.data, onItemClick) }
        is UiState.Error -> Text("Error: ${s.message}")
    }
}



@Composable
fun HomeCompose(item: List<UIModel>, onItemClick: (Int) -> Unit = {}) {
}
