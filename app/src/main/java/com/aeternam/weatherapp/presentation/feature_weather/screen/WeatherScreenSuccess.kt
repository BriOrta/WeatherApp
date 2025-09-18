package com.aeternam.weatherapp.presentation.feature_weather.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.aeternam.weatherapp.presentation.feature_weather.WeatherScreenStateHolder

@Composable
fun WeatherScreenSuccess(
    stateHolder: WeatherScreenStateHolder,
    modifier: Modifier
) {
    Column(
        modifier = modifier, verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stateHolder.weather.location)
        Text(stateHolder.weather.temperature.toString())
        Text(stateHolder.weather.condition)
    }
}