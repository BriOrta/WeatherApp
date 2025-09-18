package com.aeternam.weatherapp.domain.repository

import com.aeternam.weatherapp.domain.model.WeatherInfo

interface WeatherRepository {

    suspend fun  getWeather() :Result<WeatherInfo>
}