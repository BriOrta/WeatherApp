package com.aeternam.weatherapp.presentation.feature_weather

sealed class WeatherScreenIntent {
    data object LoadWeather : WeatherScreenIntent()
}