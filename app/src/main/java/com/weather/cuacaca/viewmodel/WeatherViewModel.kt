package com.weather.cuacaca.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.weather.cuacaca.data.local.WeatherDatabase
import com.weather.cuacaca.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(application: Application) : AndroidViewModel(application) {

    private val database = WeatherDatabase.getDatabase(application)
    private val repository = WeatherRepository(database.weatherDao())

    private val _uiState =
        MutableStateFlow<WeatherUiState>(
            WeatherUiState.Loading
        )

    val uiState: StateFlow<WeatherUiState> = _uiState

    fun searchCity(city: String) {

        viewModelScope.launch {

            _uiState.value = WeatherUiState.Loading

            try {

                val result = repository.getWeather(
                    city = city,
                    apiKey = "e3b093898de864eae8c1d253000cda59"
                )

                _uiState.value =
                    WeatherUiState.Success(result)

            } catch (e: Exception) {

                _uiState.value =
                    WeatherUiState.Error(
                        e.message ?: "Unknown Error"
                    )
            }
        }
    }
}