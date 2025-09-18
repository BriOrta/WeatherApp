package com.aeternam.weatherapp.di

import com.aeternam.weatherapp.data.repository.WeatherRepositoryMock
import com.aeternam.weatherapp.domain.repository.WeatherRepository
import com.aeternam.weatherapp.domain.usecases.GetWeather
import com.aeternam.weatherapp.domain.usecases.WeatherUsesCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideWeatherRepository() : WeatherRepository{
        return WeatherRepositoryMock()
    }

    @Provides
    @Singleton
    fun provideWeatherUseCases( weatherRepository: WeatherRepository) : WeatherUsesCases{
        return WeatherUsesCases(getWeather = GetWeather(weatherRepository));
    }

}