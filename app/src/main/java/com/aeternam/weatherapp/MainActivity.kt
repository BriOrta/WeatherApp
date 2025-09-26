package com.aeternam.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aeternam.weatherapp.presentation.badpractices.WeatherBadScreen
import com.aeternam.weatherapp.presentation.destinations.RecompositionDestination
import com.aeternam.weatherapp.presentation.destinations.WeatherBadScreenDestination
import com.aeternam.weatherapp.presentation.destinations.WeatherScreenDestination
import com.aeternam.weatherapp.presentation.feature_weather.screen.WeatherScreen
import com.aeternam.weatherapp.presentation.recomposition.RecompositionScreen
import com.aeternam.weatherapp.ui.theme.WeatherAppTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherAppTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = RecompositionDestination
                ){
                    composable<WeatherScreenDestination>{
                        WeatherScreen(navController = navController)
                    }
                    composable<WeatherBadScreenDestination>{
                        WeatherBadScreen(navController = navController)
                    }
                    composable<RecompositionDestination>{
                        RecompositionScreen(navController = navController)
                    }
                }
            }
        }
    }
}