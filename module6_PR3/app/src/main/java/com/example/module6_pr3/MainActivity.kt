package com.example.module6_pr3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.lifecycleScope
import com.example.module6_pr3.data.local.TokenDataStore
import com.example.module6_pr3.data.remote.AuthApiService
import com.example.module6_pr3.data.remote.KtorClient
import com.example.module6_pr3.data.remote.UserApiService
import com.example.module6_pr3.data.repository.AuthRepositoryImpl
import com.example.module6_pr3.data.repository.UserRepositoryImpl
import com.example.module6_pr3.domain.usecase.GetSavedTokenUseCase
import com.example.module6_pr3.domain.usecase.GetUserDetailUseCase
import com.example.module6_pr3.domain.usecase.GetUsersUseCase
import com.example.module6_pr3.domain.usecase.LoginUseCase
import com.example.module6_pr3.domain.usecase.LogoutUseCase
import com.example.module6_pr3.navigation.AppNavGraph
import com.example.module6_pr3.presentation.detail.UserDetailViewModel
import com.example.module6_pr3.presentation.list.UsersListViewModel
import com.example.module6_pr3.presentation.login.LoginViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val tokenDataStore by lazy { TokenDataStore(applicationContext) }
    private val authRepository by lazy {
        AuthRepositoryImpl(AuthApiService(KtorClient.httpClient), tokenDataStore)
    }
    private val userRepository by lazy {
        UserRepositoryImpl(UserApiService(KtorClient.httpClient))
    }

    private val loginViewModel: LoginViewModel by viewModels {
        LoginViewModel.factory(LoginUseCase(authRepository))
    }
    private val usersListViewModel: UsersListViewModel by viewModels {
        UsersListViewModel.factory(GetUsersUseCase(userRepository))
    }
    private val userDetailViewModel: UserDetailViewModel by viewModels {
        UserDetailViewModel.factory(
            GetUserDetailUseCase(userRepository),
            LogoutUseCase(authRepository)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch {
            val savedToken = GetSavedTokenUseCase(authRepository)()
            val startDestination = if (savedToken != null) "users/$savedToken" else "login"

            setContent {
                MaterialTheme {
                    AppNavGraph(
                        startDestination = startDestination,
                        loginViewModel = loginViewModel,
                        usersListViewModel = usersListViewModel,
                        userDetailViewModel = userDetailViewModel
                    )
                }
            }
        }
    }
}
