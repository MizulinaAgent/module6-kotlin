package com.example.module6_pr3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module6_pr3.presentation.detail.UserDetailScreen
import com.example.module6_pr3.presentation.detail.UserDetailViewModel
import com.example.module6_pr3.presentation.list.UsersListScreen
import com.example.module6_pr3.presentation.list.UsersListViewModel
import com.example.module6_pr3.presentation.login.LoginScreen
import com.example.module6_pr3.presentation.login.LoginViewModel

private const val ROUTE_LOGIN = "login"
private const val ROUTE_USERS = "users/{token}"
private const val ROUTE_DETAIL = "detail/{token}/{userId}"

@Composable
fun AppNavGraph(
    startDestination: String,
    loginViewModel: LoginViewModel,
    usersListViewModel: UsersListViewModel,
    userDetailViewModel: UserDetailViewModel
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {

        composable(ROUTE_LOGIN) {
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = { token ->
                    navController.navigate("users/$token") {
                        popUpTo(ROUTE_LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = ROUTE_USERS,
            arguments = listOf(navArgument("token") { type = NavType.StringType })
        ) { backStack ->
            val token = backStack.arguments?.getString("token") ?: ""
            UsersListScreen(
                viewModel = usersListViewModel,
                token = token,
                onUserClick = { userId ->
                    navController.navigate("detail/$token/$userId")
                }
            )
        }

        composable(
            route = ROUTE_DETAIL,
            arguments = listOf(
                navArgument("token") { type = NavType.StringType },
                navArgument("userId") { type = NavType.IntType }
            )
        ) { backStack ->
            val token = backStack.arguments?.getString("token") ?: ""
            val userId = backStack.arguments?.getInt("userId") ?: 0
            UserDetailScreen(
                viewModel = userDetailViewModel,
                token = token,
                userId = userId,
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(ROUTE_LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
