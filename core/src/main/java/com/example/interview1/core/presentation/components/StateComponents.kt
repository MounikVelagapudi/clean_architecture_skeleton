package com.example.interview1.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.interview1.core.presentation.UiState
import com.example.interview1.core.presentation.theme.InterviewTheme

@Composable
fun LoadingState(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorState(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message)
        Button(onClick = onRetry, modifier = Modifier.padding(top = 16.dp)) {
            Text("Retry")
        }
    }
}

@Composable
fun EmptyState(modifier: Modifier = Modifier, message: String = "Nothing here yet") {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(message)
    }
}

/** Renders the right component for each [UiState]; [content] only runs for Success. */
@Composable
fun <T> UiStateContent(
    state: UiState<T>,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (T) -> Unit
) {
    when (state) {
        UiState.Loading -> LoadingState(modifier)
        is UiState.Error -> ErrorState(state.message, onRetry, modifier)
        is UiState.Success -> Box(modifier) { content(state.data) }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoadingStatePreview() = InterviewTheme { LoadingState() }

@Preview(showBackground = true)
@Composable
private fun ErrorStatePreview() = InterviewTheme { ErrorState("No internet connection", onRetry = {}) }

@Preview(showBackground = true)
@Composable
private fun EmptyStatePreview() = InterviewTheme { EmptyState() }
