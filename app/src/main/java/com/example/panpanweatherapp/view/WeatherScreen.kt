package com.example.panpanweatherapp.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.panpanweatherapp.viewmodel.WeatherViewModel
import com.example.panpanweatherapp.viewmodel.WeatherState

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    var cityInput by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        SearchBar(
            value = cityInput,
            onValueChange = { cityInput = it },
            onSearch = { viewModel.searchWeather(cityInput) }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                when (val state = viewModel.weatherState) {
                    is WeatherState.Initial -> InitialView()
                    is WeatherState.Loading -> LoadingView()
                    is WeatherState.Success -> WeatherContent(state.data)
                    is WeatherState.Error -> ErrorView(state.message)
                }
            }
        }
    }
}