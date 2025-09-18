package com.aeternam.weatherapp.presentation.feature_weather.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.aeternam.weatherapp.presentation.feature_weather.WeatherScreenIntent
import com.aeternam.weatherapp.presentation.feature_weather.WeatherScreenState
import com.aeternam.weatherapp.presentation.feature_weather.WeatherViewModel
import com.aeternam.weatherapp.presentation.destinations.WeatherBadScreenDestination

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    navController: NavController,
    viewModel: WeatherViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(

        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                actions = {
                    IconButton(onClick = { navController.navigate(WeatherBadScreenDestination) }) {
                        Icon(
                            imageVector =Icons.Default.Lock,
                            contentDescription = "Favorite" // Important for accessibility
                        )
                    }
                },
                title = {
                    Text(text = "WeatherApp", fontWeight = FontWeight.Bold)
                })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.onIntent(WeatherScreenIntent.LoadWeather)
                }

            ) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "add note")
            }
        }, content = { innerPadding ->
            val modifier = Modifier.padding(innerPadding).fillMaxSize()
            when (val currentState = state) {
                is WeatherScreenState.Loading -> WeatherScreenLoading(modifier)
                is WeatherScreenState.Error -> WeatherScreenError(modifier)
                is WeatherScreenState.Success -> WeatherScreenSuccess(
                    currentState.stateHolder, modifier
                )
            }
        })
}