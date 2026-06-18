package com.weather.cuacaca.data.remote

data class WeatherResponse(
    val list: List<ForecastItem>
)

data class ForecastItem(
    val dt_txt: String,
    val main: MainData,
    val wind: WindData
)

data class MainData(
    val temp: Double,
    val humidity: Int
)

data class WindData(
    val speed: Double
)