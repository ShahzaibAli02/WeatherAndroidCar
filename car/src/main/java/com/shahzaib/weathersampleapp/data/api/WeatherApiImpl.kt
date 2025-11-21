package com.shahzaib.weathersampleapp.data.api

import com.shahzaib.weathersampleapp.R
import com.shahzaib.weathersampleapp.data.model.*
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

class WeatherApiImpl : WeatherApi {

    // Simulate API call with delay
    override suspend fun getCurrentWeather(location: String): Result<Weather> {
        return try {
            delay(500) // Simulate network delay
            Result.success(getMockWeatherData(location))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getWeatherForecast(location: String, days: Int): Result<Weather> {
        return try {
            delay(800) // Simulate network delay
            Result.success(getMockWeatherData(location))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getCurrentWeatherSync(location: String): Weather {
        return getMockWeatherData(location)
    }

    // Mock data generator
    private fun getMockWeatherData(location: String): Weather {
        val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        
        return Weather(
            currentTemp = "23°C",
            weatherIcon = R.drawable.ic_sunny,
            location = location,
            time = currentTime,
            humidityInfo = HumidityInfo(
                humidity = "Humidy",
                humidityTime = "8 Pm",
                perlsValue = "2.38 Pm",
                perlsSecondValue = "0.15 Pm"
            ),
            quickInfo = QuickInfo(
                temp1 = "16°C",
                temp2 = "5°",
                value = "668"
            ),
            weeklyForecast = getWeeklyForecast()
        )
    }

    private fun getWeeklyForecast(): List<WeatherDay> {
        return listOf(
            WeatherDay("Wso", "219", R.drawable.ic_sunny),
            WeatherDay("Tud", "219", R.drawable.ic_cloudy),
            WeatherDay("Thu", "220", R.drawable.ic_sunny),
            WeatherDay("Spt", "249", R.drawable.ic_sunny)
        )
    }
}