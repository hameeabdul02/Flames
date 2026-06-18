package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.database.AppDatabase
import com.example.data.repository.BiomassRepository
import com.example.ui.screens.AdminDashboard
import com.example.ui.screens.CustomerDashboard
import com.example.ui.screens.LoginScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.BiomassViewModel
import com.example.ui.viewmodel.BiomassViewModelFactory
import com.example.ui.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val db = AppDatabase.getDatabase(this@MainActivity)
                val repository = BiomassRepository(db.customerDao(), db.orderDao())
                val viewModel: BiomassViewModel = viewModel(
                    factory = BiomassViewModelFactory(repository)
                )
                
                val currentScreen by viewModel.currentScreen.collectAsState()
                
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AnimatedContent(
                        targetState = currentScreen,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        transitionSpec = {
                            fadeIn(animationSpec = tween(300)) togetherWith
                                    fadeOut(animationSpec = tween(300))
                        },
                        label = "Screen transitions"
                    ) { screen ->
                        when (screen) {
                            Screen.Login -> LoginScreen(viewModel)
                            Screen.CustomerDashboard -> CustomerDashboard(viewModel)
                            Screen.AdminDashboard -> AdminDashboard(viewModel)
                        }
                    }
                }
            }
        }
    }
}
