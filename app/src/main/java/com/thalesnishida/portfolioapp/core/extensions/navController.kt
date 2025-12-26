package com.thalesnishida.portfolioapp.core.extensions

import androidx.navigation.NavController
import com.thalesnishida.portfolioapp.ui.navigation.Route

fun NavController.navigateTo(route: Route) {
    val currentRoute = currentBackStackEntry?.destination?.route
    navigate(route) {
        currentRoute?.let {
            popUpTo(it) {
                inclusive = false
            }
        }
    }
}