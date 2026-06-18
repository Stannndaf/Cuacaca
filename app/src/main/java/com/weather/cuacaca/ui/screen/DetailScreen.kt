package com.weather.cuacaca.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(
    date: String,
    temp: String,
    humidity: String,
    wind: String
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Detail Cuaca",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Tanggal : $date")
        Text("Suhu : $temp °C")
        Text("Humidity : $humidity %")
        Text("Angin : $wind m/s")
    }
}