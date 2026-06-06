package com.example.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.ColorConflictScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DecisionSpeedScreen
import com.example.ui.screens.LightningReflexScreen
import com.example.viewmodel.MainViewModel

object Routes {
    const val DASHBOARD = "dashboard"
    const val LIGHTNING = "lightning"
    const val COLOR_CONFLICT = "color_conflict"
    const val DECISION = "decision"
    const val RANKING = "ranking"
}

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.DASHBOARD) {
        composable(Routes.DASHBOARD) {
            DashboardScreen(
                viewModel = viewModel,
                onNavigateToLightning = { navController.navigate(Routes.LIGHTNING) },
                onNavigateToColor = { navController.navigate(Routes.COLOR_CONFLICT) },
                onNavigateToDecision = { navController.navigate(Routes.DECISION) },
                onNavigateToRanking = { navController.navigate(Routes.RANKING) }
            )
        }
        composable(Routes.LIGHTNING) {
            LightningReflexScreen(viewModel = viewModel) {
                navController.popBackStack()
            }
        }
        composable(Routes.COLOR_CONFLICT) {
            ColorConflictScreen(viewModel = viewModel) {
                navController.popBackStack()
            }
        }
        composable(Routes.DECISION) {
            DecisionSpeedScreen(viewModel = viewModel) {
                navController.popBackStack()
            }
        }
        composable(Routes.RANKING) {
            com.example.ui.screens.RankingScreen(viewModel = viewModel) {
                navController.popBackStack()
            }
        }
    }
}
