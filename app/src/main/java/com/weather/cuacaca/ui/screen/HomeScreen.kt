package com.weather.cuacaca.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.weather.cuacaca.viewmodel.WeatherUiState
import com.weather.cuacaca.viewmodel.WeatherViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    weatherViewModel: WeatherViewModel = viewModel()
) {

    var city by remember {
        mutableStateOf("")
    }

    val uiState by weatherViewModel
        .uiState
        .collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Cuacaca",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = {
                Text("Masukkan Kota")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (city.isNotBlank()) {
                    weatherViewModel.searchCity(city)
                }
            }
        ) {
            Text("Cari Cuaca")
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (val state = uiState) {

            is WeatherUiState.Loading -> {
                CircularProgressIndicator()
            }

            is WeatherUiState.Error -> {
                Text(
                    text = "Error: ${state.message}"
                )
            }

            is WeatherUiState.Success -> {

                LazyColumn {

                    items(state.data.list) { forecast ->

                        ElevatedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {

                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {

                                Text(
                                    text = forecast.dt_txt
                                )

                                Text(
                                    text = "Suhu: ${forecast.main.temp}°C"
                                )

                                Text(
                                    text = "Humidity: ${forecast.main.humidity}%"
                                )

                                Text(
                                    text = "Angin: ${forecast.wind.speed} m/s"
                                )

                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )

                                Button(
                                    onClick = {
                                        navController.navigate(
                                            "detail/" +
                                                    forecast.dt_txt + "/" +
                                                    forecast.main.temp + "/" +
                                                    forecast.main.humidity + "/" +
                                                    forecast.wind.speed
                                        )
                                    }
                                ) {
                                    Text("Lihat Detail")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}