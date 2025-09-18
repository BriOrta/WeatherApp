package com.aeternam.weatherapp.presentation

sealed class WeatherScreenUiEvent {

    data object NavigateToBadScreen : WeatherScreenUiEvent()

}