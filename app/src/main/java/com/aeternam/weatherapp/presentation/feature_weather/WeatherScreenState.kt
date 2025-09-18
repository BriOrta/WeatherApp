package com.aeternam.weatherapp.presentation.feature_weather

sealed class WeatherScreenState {

    data object Loading : WeatherScreenState()
    data object Error : WeatherScreenState()
    data class Success(val stateHolder: WeatherScreenStateHolder) : WeatherScreenState()

}