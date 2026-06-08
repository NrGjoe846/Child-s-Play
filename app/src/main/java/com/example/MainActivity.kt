package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.screens.MainDisplayHost
import com.example.ui.screens.CandyLearnViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Supports borderless status bars & notches seamlessly 
        enableEdgeToEdge()
        
        setContent {
            MyApplicationTheme {
                val vm: CandyLearnViewModel = viewModel()
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    MainDisplayHost(viewModel = vm)
                }
            }
        }
    }
}
