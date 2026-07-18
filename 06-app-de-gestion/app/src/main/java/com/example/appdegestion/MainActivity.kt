package com.example.appdegestion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.appdegestion.ui.TaskNavHost
import com.example.appdegestion.ui.TaskViewModel
import com.example.appdegestion.ui.theme.AppDeGestionTheme

class MainActivity : ComponentActivity() {

    // El ViewModel se crea con su Factory (necesita Application para acceder a Room).
    private val taskViewModel: TaskViewModel by viewModels {
        TaskViewModel.Factory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppDeGestionTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TaskNavHost(viewModel = taskViewModel)
                }
            }
        }
    }
}
