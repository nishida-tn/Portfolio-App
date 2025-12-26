package com.thalesnishida.portfolioapp.ui.navigation

import androidx.navigation.NavController
import kotlinx.serialization.Serializable

@Serializable
abstract class Route {
    fun navigate(navController: NavController){
        when(this){
            is Home -> navController.homeScreen()
        }
    }
}

@Serializable
data object Home: Route()