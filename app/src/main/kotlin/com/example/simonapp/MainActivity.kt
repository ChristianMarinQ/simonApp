package com.example.simonapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.simonapp.core.navigation.AppNavigation
import com.example.simonapp.core.theme.SimonAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimonAppTheme {
                AppNavigation()
            }
        }
    }
}
