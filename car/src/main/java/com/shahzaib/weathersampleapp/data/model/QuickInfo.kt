package com.shahzaib.weathersampleapp.data.model

data class QuickInfo(
    val temp1: String,
    val temp2: String,
    val value: String,
    val selectedPeriod: TimePeriod = TimePeriod.SART
)