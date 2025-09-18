package com.aeternam.weatherapp.presentation.feature_weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aeternam.weatherapp.domain.usecases.WeatherUsesCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    val usesCases: WeatherUsesCases
) : ViewModel() {

    private var job: Job? = null
    private val _state = MutableStateFlow<WeatherScreenState>(WeatherScreenState.Loading)
    val state: StateFlow<WeatherScreenState> = _state

    private val _uiEvent = MutableSharedFlow<WeatherScreenUiEvent>()
    val uiEvent: SharedFlow<WeatherScreenUiEvent> = _uiEvent

    init {

        getWeather()
    }

    fun onIntent(intent : WeatherScreenIntent){
        when(intent){
            WeatherScreenIntent.LoadWeather -> getWeather()
        }
    }

    private fun getWeather() {
        job?.cancel()

        _state.value = WeatherScreenState.Loading
        job = viewModelScope.launch {
            val result = usesCases.getWeather()


            result.fold(onSuccess = {
                _state.value = WeatherScreenState.Success(WeatherScreenStateHolder(it))
            }, onFailure = {
                _state.value = WeatherScreenState.Error
            })

        }
    }
}