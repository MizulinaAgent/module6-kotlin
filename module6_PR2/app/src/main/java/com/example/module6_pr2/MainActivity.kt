package com.example.module6_pr2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import com.example.module6_pr2.data.local.TokenDataStore
import com.example.module6_pr2.data.remote.KtorClient
import com.example.module6_pr2.data.remote.NobelPrizeApiService
import com.example.module6_pr2.data.repository.NobelPrizeRepositoryImpl
import com.example.module6_pr2.domain.usecase.AddFavoriteUseCase
import com.example.module6_pr2.domain.usecase.GetLaureateDetailUseCase
import com.example.module6_pr2.domain.usecase.GetNobelLaureatesUseCase
import com.example.module6_pr2.domain.usecase.RemoveFavoriteUseCase
import com.example.module6_pr2.navigation.AppNavGraph
import com.example.module6_pr2.presentation.detail.NobelPrizeDetailViewModel
import com.example.module6_pr2.presentation.list.NobelPrizeListViewModel
import com.example.module6_pr2.presentation.login.LoginViewModel

class MainActivity : ComponentActivity() {

    private val tokenDataStore by lazy { TokenDataStore(applicationContext) }

    private val apiService by lazy { NobelPrizeApiService(KtorClient.httpClient) }

    private val repository by lazy {
        NobelPrizeRepositoryImpl(apiService, tokenDataStore)
    }

    private val loginViewModel: LoginViewModel by viewModels {
        LoginViewModel.factory(apiService, tokenDataStore)
    }

    private val listViewModel: NobelPrizeListViewModel by viewModels {
        NobelPrizeListViewModel.factory(
            GetNobelLaureatesUseCase(repository),
            AddFavoriteUseCase(repository),
            RemoveFavoriteUseCase(repository)
        )
    }

    private val detailViewModel: NobelPrizeDetailViewModel by viewModels {
        NobelPrizeDetailViewModel.factory(GetLaureateDetailUseCase(repository))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavGraph(
                    loginViewModel = loginViewModel,
                    listViewModel = listViewModel,
                    detailViewModel = detailViewModel
                )
            }
        }
    }
}
