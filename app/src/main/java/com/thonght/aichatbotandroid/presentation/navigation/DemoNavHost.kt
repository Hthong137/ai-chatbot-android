package com.thonght.aichatbotandroid.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.thonght.aichatbotandroid.presentation.ui.home.HomeRoute
import com.thonght.aichatbotandroid.presentation.ui.home.HomeViewModel

@Composable
fun DemoNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeRoute(viewModel = viewModel())
        }
    }
}
