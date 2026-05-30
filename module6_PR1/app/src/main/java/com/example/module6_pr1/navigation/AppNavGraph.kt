package com.example.module6_pr1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.module6_pr1.presentation.ui.screen.PhotoDetailScreen
import com.example.module6_pr1.presentation.ui.screen.PhotoListScreen
import com.example.module6_pr1.presentation.viewmodel.PhotoViewModel

object Routes {
    const val LIST = "list"
    const val DETAIL = "detail"
}

@Composable
fun AppNavGraph(viewModel: PhotoViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            PhotoListScreen(
                viewModel = viewModel,
                onPhotoClick = { id -> navController.navigate("${Routes.DETAIL}/$id") }
            )
        }
        composable("${Routes.DETAIL}/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: return@composable
            PhotoDetailScreen(
                viewModel = viewModel,
                photoId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
