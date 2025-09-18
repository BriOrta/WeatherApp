package com.aeternam.weatherapp.domain.usecases

import com.aeternam.weatherapp.domain.model.WeatherInfo
import com.aeternam.weatherapp.domain.repository.WeatherRepository

class GetWeather(private val repository: WeatherRepository) {

    suspend operator fun invoke(): Result<WeatherInfo> {
        return repository.getWeather()
    }
}