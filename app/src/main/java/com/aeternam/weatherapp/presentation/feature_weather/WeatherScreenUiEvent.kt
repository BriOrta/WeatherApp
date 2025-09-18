package com.aeternam.weatherapp.presentation.feature_weather

sealed class WeatherScreenUiEvent {

    data object NavigateToBadScreen : WeatherScreenUiEvent()

}