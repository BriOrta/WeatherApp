package com.aeternam.weatherapp.presentation

sealed class WeatherScreenState {

    data object Loading : WeatherScreenState()
    data object Error : WeatherScreenState()
    data class Success(val stateHolder: WeatherScreenStateHolder) : WeatherScreenState()

}