package com.shahzaib.weathersampleapp.data.api

import com.shahzaib.weathersampleapp.data.model.Weather

interface WeatherApi {
    suspend fun getCurrentWeather(location: String): Result<Weather>
    suspend fun getWeatherForecast(location: String, days: Int): Result<Weather>
    fun getCurrentWeatherSync(location: String): Weather
}