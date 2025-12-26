package com.thalesnishida.portfolioapp.ui.navigation

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.thalesnishida.portfolioapp.core.extensions.navigateTo
import com.thalesnishida.portfolioapp.ui.features.home.HomeScreen
import com.thalesnishida.portfolioapp.ui.features.home.HomeViewModelImpl

fun NavGraphBuilder.homeScreen(navController: NavController) {
    composable<Home> {
        HomeScreen(
            viewModel = hiltViewModel<HomeViewModelImpl>()
        )
    }
}

fun NavController.homeScreen() {
    navigateTo(Home)
}