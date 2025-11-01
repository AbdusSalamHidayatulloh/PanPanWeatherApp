package com.example.panpanweatherapp.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.panpanweatherapp.R
import com.example.panpanweatherapp.model.WeatherResponse

@Composable
fun getPandaImage(weatherType: String): Int {
    return when (weatherType.lowercase()) {
        "clear" -> R.drawable.blue_and_black_bold_typography_quote_poster_3
        "rain" -> R.drawable.blue_and_black_bold_typography_quote_poster_2
        "clouds" -> R.drawable.blue_and_black_bold_typography_quote_poster
        else -> R.drawable.blue_and_black_bold_typography_quote_poster_3
    }
}
@Composable
fun WeatherContent(
    data: WeatherResponse,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // City Name
            Text(text = data.name, fontSize = 32.sp)

            // Weather Type
            Text(text = data.weather[0].main, fontSize = 24.sp)

            // Panda Image based on weather
            Image(
                painter = painterResource(id = getPandaImage(data.weather[0].main)),
                contentDescription = "Panda ${data.weather[0].main}",
                modifier = Modifier
                    .size(150.dp)
                    .padding(16.dp)
            )

            // Temperature
            Text(text = "${data.main.temp}°C", fontSize = 48.sp)

            Spacer(modifier = Modifier.height(24.dp))

            WeatherDetailRow("Description", data.weather[0].description)
            WeatherDetailRow("Humidity", "${data.main.humidity}%")
            WeatherDetailRow("Pressure", "${data.main.pressure} hPa")
            WeatherDetailRow("Wind Speed", "${data.wind.speed} m/s")
            WeatherDetailRow("Clouds", "${data.clouds.all}%")
        }
    }
}

@Composable
fun WeatherDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 16.sp)
        Text(
            text = value,
            fontSize = 16.sp,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}