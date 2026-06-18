package com.weather.cuacaca.data.repository

import com.weather.cuacaca.data.local.WeatherDao
import com.weather.cuacaca.data.local.WeatherEntity
import com.weather.cuacaca.data.remote.RetrofitClient
import com.weather.cuacaca.data.remote.WeatherResponse

class WeatherRepository(
    private val weatherDao: WeatherDao
) {

    suspend fun getWeather(
        city: String,
        apiKey: String
    ): WeatherResponse {

        val response = RetrofitClient.api.getForecast(
            city = city,
            apiKey = apiKey
        )

        val firstForecast = response.list.firstOrNull()

        if (firstForecast != null) {

            weatherDao.insertWeather(
                WeatherEntity(
                    city = city,
                    date = firstForecast.dt_txt,
                    temperature = firstForecast.main.temp,
                    humidity = firstForecast.main.humidity,
                    windSpeed = firstForecast.wind.speed
                )
            )
        }

        return response
    }

    suspend fun getLastWeather(): WeatherEntity? {
        return weatherDao.getLastWeather()
    }
}