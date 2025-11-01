package com.example.panpanweatherapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.panpanweatherapp.model.WeatherResponse
import com.example.panpanweatherapp.repository.MockWeatherRepository
import com.example.panpanweatherapp.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel(
    //private val repository: MockWeatherRepository = MockWeatherRepository()
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {

    var weatherState by mutableStateOf<WeatherState>(WeatherState.Initial)
        private set

    fun searchWeather(city: String) {
        if (city.isBlank()) return

        viewModelScope.launch {
            weatherState = WeatherState.Loading
            repository.getWeather(city).fold(
                onSuccess = { weatherState = WeatherState.Success(it) },
                onFailure = { weatherState = WeatherState.Error(it.message ?: "Unknown error") }
            )
        }
    }
}

sealed class WeatherState {
    object Initial : WeatherState()
    object Loading : WeatherState()
    data class Success(val data: WeatherResponse) : WeatherState()
    data class Error(val message: String) : WeatherState()
}