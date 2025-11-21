package com.shahzaib.weathersampleapp.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shahzaib.weathersampleapp.data.model.Weather
import com.shahzaib.weathersampleapp.data.repository.MainRepository
import com.shahzaib.weathersampleapp.utils.Resource
import kotlinx.coroutines.launch

class MainViewModel(private val repository: MainRepository) : ViewModel() {

    private val _weatherData = MutableLiveData<Resource<Weather>>()
    val weatherData: LiveData<Resource<Weather>> = _weatherData

    private val _currentLocation = MutableLiveData<String>()
    val currentLocation: LiveData<String> = _currentLocation

    init {
        _currentLocation.value = "Aparic"
        loadWeatherData("Aparic")
    }

    fun loadWeatherData(location: String) {
        viewModelScope.launch {
            _weatherData.postValue(Resource.Loading())
            
            val result = repository.getCurrentWeather(location)
            
            result.onSuccess { weather ->
                _weatherData.postValue(Resource.Success(weather))
            }.onFailure { error ->
                _weatherData.postValue(Resource.Error(error.message ?: "Unknown error occurred"))
            }
        }
    }

    fun refreshWeather() {
        _currentLocation.value?.let { location ->
            loadWeatherData(location)
        }
    }

    fun changeLocation(location: String) {
        _currentLocation.value = location
        loadWeatherData(location)
    }
}