package com.aeternam.weatherapp.domain.model

data class WeatherInfo (
    val temperature: Int,
    val condition: String,
    val location: String
)