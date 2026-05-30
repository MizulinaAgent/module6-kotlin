package com.example.module6_pr7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.module6_pr7.ui.theme.Module6_PR7Theme

class MainActivity : ComponentActivity() {

    private val viewModel: BleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Module6_PR7Theme {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}
