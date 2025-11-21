package com.shahzaib.weathersampleapp.data.model

data class Weather(
    val currentTemp: String,
    val weatherIcon: Int,
    val location: String,
    val time: String,
    val humidityInfo: HumidityInfo,
    val quickInfo: QuickInfo,
    val weeklyForecast: List<WeatherDay>,
    val selectedMode: WeatherMode = WeatherMode.MODE,
    val selectedLocation: String = "Aparic"
)

enum class WeatherMode {
    DAY, MODE
}

enum class TimePeriod {
    SART, MOP, NIGHT
}