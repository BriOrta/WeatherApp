package com.aeternam.weatherapp.presentation

sealed class WeatherScreenIntent {
    data object LoadWeather : WeatherScreenIntent()
}