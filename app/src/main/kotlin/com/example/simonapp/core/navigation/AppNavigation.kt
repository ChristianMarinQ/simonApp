package com.example.simonapp.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.simonapp.features.game.GameScreen
import com.example.simonapp.features.home.HomeScreen
import com.example.simonapp.features.results.ResultsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MainRoutes.Home.route
    ) {
        composable(MainRoutes.Home.route) {
            HomeScreen(
                onStartGame = { playerName ->
                    navController.navigate(MainRoutes.Game.createRoute(playerName))
                }
            )
        }

        composable(
            route = MainRoutes.Game.route,
            arguments = listOf(
                navArgument("playerName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val playerName = backStackEntry.arguments?.getString("playerName") ?: ""
            GameScreen(
                playerName = playerName,
                onGameOver = { name, score ->
                    navController.navigate(MainRoutes.Results.createRoute(name, score)) {
                        popUpTo(MainRoutes.Home.route) { inclusive = false }
                    }
                }
            )
        }

        composable(
            route = MainRoutes.Results.route,
            arguments = listOf(
                navArgument("playerName") { type = NavType.StringType },
                navArgument("score") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val playerName = backStackEntry.arguments?.getString("playerName") ?: ""
            val score = backStackEntry.arguments?.getInt("score") ?: 0
            ResultsScreen(
                playerName = playerName,
                score = score,
                onRestart = {
                    navController.navigate(MainRoutes.Home.route) {
                        popUpTo(MainRoutes.Home.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
