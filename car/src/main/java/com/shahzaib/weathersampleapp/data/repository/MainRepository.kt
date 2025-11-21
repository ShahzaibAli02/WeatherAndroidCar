package com.shahzaib.weathersampleapp.data.repository

import com.shahzaib.weathersampleapp.data.api.WeatherApi
import com.shahzaib.weathersampleapp.data.model.Weather

class MainRepository(private val weatherApi: WeatherApi) {

    suspend fun getCurrentWeather(location: String): Result<Weather> {
        return weatherApi.getCurrentWeather(location)
    }

    suspend fun getWeatherForecast(location: String, days: Int = 7): Result<Weather> {
        return weatherApi.getWeatherForecast(location, days)
    }

    fun getCurrentWeatherSync(location: String): Weather {
        return weatherApi.getCurrentWeatherSync(location)
    }
}