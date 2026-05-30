package com.example.module6_pr2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module6_pr2.presentation.detail.NobelPrizeDetailScreen
import com.example.module6_pr2.presentation.detail.NobelPrizeDetailViewModel
import com.example.module6_pr2.presentation.list.NobelPrizeListScreen
import com.example.module6_pr2.presentation.list.NobelPrizeListViewModel
import com.example.module6_pr2.presentation.login.LoginScreen
import com.example.module6_pr2.presentation.login.LoginViewModel

@Composable
fun AppNavGraph(
    loginViewModel: LoginViewModel,
    listViewModel: NobelPrizeListViewModel,
    detailViewModel: NobelPrizeDetailViewModel
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            val loginState by loginViewModel.state.collectAsState()
            LaunchedEffect(loginState) {
                if (loginState is LoginViewModel.LoginState.Success) {
                    navController.navigate("list") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            }
            if (loginState !is LoginViewModel.LoginState.Success) {
                LoginScreen(viewModel = loginViewModel)
            }
        }

        composable("list") {
            val loginState by loginViewModel.state.collectAsState()
            LaunchedEffect(loginState) {
                if (loginState is LoginViewModel.LoginState.Idle) {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }
            NobelPrizeListScreen(
                viewModel = listViewModel,
                onItemClick = { prizeId -> navController.navigate("detail/$prizeId") },
                onLogout = { loginViewModel.logout() }
            )
        }

        composable(
            route = "detail/{prizeId}",
            arguments = listOf(navArgument("prizeId") { type = NavType.IntType })
        ) { backStack ->
            val prizeId = backStack.arguments?.getInt("prizeId") ?: 0
            NobelPrizeDetailScreen(
                viewModel = detailViewModel,
                prizeId = prizeId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
