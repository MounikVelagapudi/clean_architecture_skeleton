package com.example.interview1.presentation.navigation

import kotlinx.serialization.Serializable

/** Type-safe routes. Add a new screen = add an object/data class here + a composable<...> in AppNavHost. */
@Serializable
data object Home

@Serializable
data class Detail(val id: Int)

@Serializable
data object CreatePost
