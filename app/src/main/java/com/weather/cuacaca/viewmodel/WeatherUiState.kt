package com.weather.cuacaca.viewmodel

import com.weather.cuacaca.data.remote.WeatherResponse

sealed class WeatherUiState {

    object Loading : WeatherUiState()

    data class Success(
        val data: WeatherResponse
    ) : WeatherUiState()

    data class Error(
        val message: String
    ) : WeatherUiState()
}