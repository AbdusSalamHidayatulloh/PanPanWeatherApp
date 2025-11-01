package com.example.panpanweatherapp.repository

import com.example.panpanweatherapp.model.WeatherResponse
import com.example.panpanweatherapp.service.WeatherService

class WeatherRepository(
    private val service: WeatherService = WeatherService.create()
) {
    suspend fun getWeather(city: String): Result<WeatherResponse> {
        return try {
            val response = service.getWeather(
                city = city,
                apiKey = WeatherService.API_KEY
            )
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}