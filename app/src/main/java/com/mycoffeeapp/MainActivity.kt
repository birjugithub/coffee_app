package com.mycoffeeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mycoffeeapp.presentation.navigation.NavGraph
import com.mycoffeeapp.presentation.screens.homeScreen.HomeScreen
import com.mycoffeeapp.presentation.theme.MyCoffeeAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCoffeeAppTheme {
               // HomeScreen()
                NavGraph()
            }
        }
    }
}
