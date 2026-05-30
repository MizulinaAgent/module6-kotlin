package com.example.module6_pr1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import com.example.module6_pr1.data.remote.RetrofitClient
import com.example.module6_pr1.data.repository.PhotoRepositoryImpl
import com.example.module6_pr1.domain.usecase.GetPhotosUseCase
import com.example.module6_pr1.navigation.AppNavGraph
import com.example.module6_pr1.presentation.viewmodel.PhotoViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: PhotoViewModel by viewModels {
        val repository = PhotoRepositoryImpl(RetrofitClient.photoApi)
        PhotoViewModel.factory(GetPhotosUseCase(repository))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavGraph(viewModel = viewModel)
            }
        }
    }
}
