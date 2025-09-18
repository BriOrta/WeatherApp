package com.aeternam.weatherapp.data.repository

import com.aeternam.weatherapp.domain.model.WeatherInfo
import com.aeternam.weatherapp.domain.repository.WeatherRepository
import kotlinx.coroutines.delay
import kotlin.random.Random
/**
 * Represents an API call to get the WeatherInfo with possible exceptions
 * */
class WeatherRepositoryMock : WeatherRepository {
    override suspend fun getWeather(): Result<WeatherInfo> {
        // Simulate network latency
        delay(2000)

        // Simulate a chance of network failure
        if (Random.nextBoolean()) {
            return Result.failure(Exception("Failed to connect to the weather service. Please check your connection."))
        }

        // Return mocked data on success
        return Result.success(
            WeatherInfo(
                temperature = Random.nextInt(10, 30),
                condition = listOf("Sunny", "Cloudy", "Rainy", "Windy").random(),
                location = listOf("Kotlin City", "Swift city", "Lumiere", "Yharnam").random()
            )
        )
    }


}