package com.example.panpanweatherapp.repository

import com.example.panpanweatherapp.model.WeatherResponse
import com.example.panpanweatherapp.model.Main
import com.example.panpanweatherapp.model.Weather
import com.example.panpanweatherapp.model.Wind
import com.example.panpanweatherapp.model.Clouds
import kotlinx.coroutines.delay

class MockWeatherRepository {

    suspend fun getWeather(city: String): Result<WeatherResponse> {
        delay(1000)

        return when (city.lowercase()) {
            "jakarta", "clear" -> Result.success(getMockClearWeather())
            "london", "rain" -> Result.success(getMockRainWeather())
            "tokyo", "clouds" -> Result.success(getMockCloudyWeather())
            "error" -> Result.failure(Exception("City not found"))
            else -> Result.success(getMockClearWeather())
        }
    }

    private fun getMockClearWeather(): WeatherResponse {
        return WeatherResponse(
            name = "Jakarta",
            main = Main(
                temp = 31.0,
                feels_like = 35.0,
                humidity = 69,
                pressure = 1013
            ),
            weather = listOf(
                Weather(
                    main = "Clear",
                    description = "clear sky",
                    icon = "01d"
                )
            ),
            wind = Wind(speed = 3.5),
            clouds = Clouds(all = 0)
        )
    }

    private fun getMockRainWeather(): WeatherResponse {
        return WeatherResponse(
            name = "London",
            main = Main(
                temp = 18.0,
                feels_like = 17.0,
                humidity = 85,
                pressure = 1010
            ),
            weather = listOf(
                Weather(
                    main = "Rain",
                    description = "light rain",
                    icon = "10d"
                )
            ),
            wind = Wind(speed = 5.2),
            clouds = Clouds(all = 75)
        )
    }

    private fun getMockCloudyWeather(): WeatherResponse {
        return WeatherResponse(
            name = "Tokyo",
            main = Main(
                temp = 25.0,
                feels_like = 26.0,
                humidity = 70,
                pressure = 1015
            ),
            weather = listOf(
                Weather(
                    main = "Clouds",
                    description = "scattered clouds",
                    icon = "04d"
                )
            ),
            wind = Wind(speed = 4.0),
            clouds = Clouds(all = 60)
        )
    }
}