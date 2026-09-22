package com.example.interview1.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.interview1.core.presentation.components.AppScaffold
import com.example.interview1.presentation.ui.CreatePostScreen
import com.example.interview1.presentation.ui.DetailScreen
import com.example.interview1.presentation.ui.HomeScreen

/**
 * Root of the app UI: one [AppScaffold] hosting the [NavHost].
 * Title and back button follow the current destination.
 */
@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination

    val title = when {
        destination?.hasRoute<Detail>() == true -> "Detail"
        destination?.hasRoute<CreatePost>() == true -> "New post"
        else -> "Home"
    }
    val canGoBack = navController.previousBackStackEntry != null
    val onBack: (() -> Unit)? = if (canGoBack) {
        { navController.popBackStack() }
    } else {
        null
    }

    AppScaffold(
        title = title,
        onBack = onBack,
        actions = {
            if (destination?.hasRoute<Home>() == true) {
                TextButton(onClick = { navController.navigate(CreatePost) }) { Text("New") }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Home,
            modifier = Modifier.padding(padding)
        ) {
            composable<Home> {
                HomeScreen(onItemClick = { id -> navController.navigate(Detail(id)) })
            }
            composable<Detail> { entry ->
                DetailScreen(id = entry.toRoute<Detail>().id)
            }
            composable<CreatePost> {
                CreatePostScreen()
            }
        }
    }
}
