package com.example.simonapp.core.navigation

sealed class MainRoutes(val route: String) {
    object Home : MainRoutes("home")
    object Game : MainRoutes("game/{playerName}") {
        fun createRoute(playerName: String) = "game/$playerName"
    }
    object Results : MainRoutes("results/{playerName}/{score}") {
        fun createRoute(playerName: String, score: Int) = "results/$playerName/$score"
    }
}
