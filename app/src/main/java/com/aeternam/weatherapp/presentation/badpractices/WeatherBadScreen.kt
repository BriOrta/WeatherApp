package com.aeternam.weatherapp.presentation.badpractices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.aeternam.weatherapp.data.repository.WeatherRepositoryMock
import com.aeternam.weatherapp.domain.model.WeatherInfo
import com.aeternam.weatherapp.presentation.feature_weather.WeatherScreenStateHolder
import com.aeternam.weatherapp.presentation.destinations.WeatherScreenDestination
import com.aeternam.weatherapp.presentation.feature_weather.screen.WeatherScreenLoading
import com.aeternam.weatherapp.presentation.feature_weather.screen.WeatherScreenSuccess
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherBadScreen(
    navController: NavController,
    weatherRepository: WeatherRepositoryMock = WeatherRepositoryMock()
) {
    var state by remember { mutableStateOf(WeatherInfo(-1, "", "")) }

    val scope = rememberCoroutineScope()
    var job: Job? = null

    var isLoading by remember { mutableStateOf(false) }

    fun getWeather() {
        job?.cancel()
        if (isLoading) return
        isLoading = true
        job = scope.launch {
            val res = weatherRepository.getWeather()
            res.fold(onSuccess = {
                state = it
            }, onFailure = {
                state = WeatherInfo(-1, "An error has ocurred", "Couldn't load weather")
            })

            isLoading = false
        }
    }
    LaunchedEffect(Unit) {
        getWeather()
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    getWeather()
                }

            ) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "add note")
            }
        },
        topBar = {
            TopAppBar(
                actions = {
                    IconButton(onClick = { navController.navigate(WeatherScreenDestination) }) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Favorite" // Important for accessibility
                        )
                    }
                },
                title = { Text("WeatherAppBadPractices") })
        },
        content = { innerPadding ->

            Column(modifier = Modifier.padding(innerPadding)) {
                if (isLoading) {
                    WeatherScreenLoading(Modifier.fillMaxSize())
                } else {
                    WeatherScreenSuccess(WeatherScreenStateHolder(state), Modifier.fillMaxSize())
                }
            }

        })
}