package com.shahzaib.weathersampleapp.ui.main


import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.shahzaib.weathersampleapp.R
import com.shahzaib.weathersampleapp.data.api.WeatherApi
import com.shahzaib.weathersampleapp.data.api.WeatherApiImpl
import com.shahzaib.weathersampleapp.data.model.Weather
import com.shahzaib.weathersampleapp.data.model.WeatherDay
import com.shahzaib.weathersampleapp.data.repository.MainRepository
import com.shahzaib.weathersampleapp.utils.Resource

class MainActivity : AppCompatActivity() {
    // Header
    private var tvWeatherTitle : TextView? = null
    private var tvTime : TextView? = null

    // Current Weather Card
    private var cardCurrentWeather : CardView? = null
    private var ivWeatherIcon : ImageView? = null
    private var tvCurrentTemp : TextView? = null
    private var btnDay : TextView? = null
    private var btnMode : TextView? = null
    private var tvHumidityLabel : TextView? = null
    private var tvHumidity : TextView? = null
    private var tvHumidityTime : TextView? = null
    private var tvPerls : TextView? = null
    private var tvPerlsValue : TextView? = null
    private var tvPerlsSecond : TextView? = null
    private var tvPerlsSecondValue : TextView? = null

    // Quick Info Card
    private var cardQuickInfo : CardView? = null
    private var btnAparic : TextView? = null
    private var btnHeather : TextView? = null
    private var tvQuickTemp1 : TextView? = null
    private var tvQuickTemp2 : TextView? = null
    private var tvQuickValue : TextView? = null
    private var btnSart : TextView? = null
    private var btnMop : TextView? = null
    private var btnNight : TextView? = null

    // Weather Day Items (Weekly Forecast)
    private var dayWso : View? = null
    private var dayTud : View? = null
    private var dayThu : View? = null
    private var daySpt : View? = null

    // Variables for day items
    private var tvDayNameWso : TextView? = null
    private var tvDayTempWso : TextView? = null
    private var ivDayIconWso : ImageView? = null

    private var tvDayNameTud : TextView? = null
    private var tvDayTempTud : TextView? = null
    private var ivDayIconTud : ImageView? = null

    private var tvDayNameThu : TextView? = null
    private var tvDayTempThu : TextView? = null
    private var ivDayIconThu : ImageView? = null

    private var tvDayNameSpt : TextView? = null
    private var tvDayTempSpt : TextView? = null
    private var ivDayIconSpt : ImageView? = null

    // ViewModel
    private var viewModel : MainViewModel? = null

    override fun onCreate(savedInstanceState : Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hide action bar if needed
        if (getSupportActionBar() != null) {
            getSupportActionBar()!!.hide()
        }

        // Initialize ViewModel
        setupViewModel()

        // Initialize all views
        initializeViews()

        // Set up click listeners
        setupClickListeners()

        // Observe weather data
        observeWeatherData()
    }

    private fun setupViewModel() { // Create dependencies
        val weatherApi : WeatherApi = WeatherApiImpl()
        val repository = MainRepository(weatherApi)
//        val factory : MainViewModelFactory = MainViewModelFactory(repository)

        // Create ViewModel
//        viewModel = ViewModelProvider(
//            this ,
//            factory
//        ).get<MainViewModel?>(MainViewModel::class.java)
//
        viewModel =MainViewModel(repository)
    }

    private fun initializeViews() { // Header
        tvWeatherTitle = findViewById<TextView?>(R.id.tvWeatherTitle)
        tvTime = findViewById<TextView?>(R.id.tvTime)

        // Current Weather Card
        cardCurrentWeather = findViewById<CardView?>(R.id.cardCurrentWeather)
        ivWeatherIcon = findViewById<ImageView?>(R.id.ivWeatherIcon)
        tvCurrentTemp = findViewById<TextView?>(R.id.tvCurrentTemp)
        btnDay = findViewById<TextView?>(R.id.btnDay)
        btnMode = findViewById<TextView?>(R.id.btnMode)
        tvHumidityLabel = findViewById<TextView?>(R.id.tvHumidityLabel)
        tvHumidity = findViewById<TextView?>(R.id.tvHumidity)
        tvHumidityTime = findViewById<TextView?>(R.id.tvHumidityTime)
        tvPerls = findViewById<TextView?>(R.id.tvPerls)
        tvPerlsValue = findViewById<TextView?>(R.id.tvPerlsValue)
        tvPerlsSecond = findViewById<TextView?>(R.id.tvPerlsSecond)
        tvPerlsSecondValue = findViewById<TextView?>(R.id.tvPerlsSecondValue)

        // Quick Info Card
        cardQuickInfo = findViewById<CardView?>(R.id.cardQuickInfo)
        btnAparic = findViewById<TextView?>(R.id.btnAparic)
        btnHeather = findViewById<TextView?>(R.id.btnHeather)
        tvQuickTemp1 = findViewById<TextView?>(R.id.tvQuickTemp1)
        tvQuickTemp2 = findViewById<TextView?>(R.id.tvQuickTemp2)
        tvQuickValue = findViewById<TextView?>(R.id.tvQuickValue)
        btnSart = findViewById<TextView?>(R.id.btnSart)
        btnMop = findViewById<TextView?>(R.id.btnMop)
        btnNight = findViewById<TextView?>(R.id.btnNight)

        // Weather Day Items
        dayWso = findViewById<View?>(R.id.dayWso)
        dayTud = findViewById<View?>(R.id.dayTud)
        dayThu = findViewById<View?>(R.id.dayThu)
        daySpt = findViewById<View?>(R.id.daySpt)

        // Initialize day item components
        tvDayNameWso = dayWso!!.findViewById<TextView?>(R.id.tvDayName)
        tvDayTempWso = dayWso!!.findViewById<TextView?>(R.id.tvDayTemp)
        ivDayIconWso = dayWso!!.findViewById<ImageView?>(R.id.ivDayIcon)

        tvDayNameTud = dayTud!!.findViewById<TextView?>(R.id.tvDayName)
        tvDayTempTud = dayTud!!.findViewById<TextView?>(R.id.tvDayTemp)
        ivDayIconTud = dayTud!!.findViewById<ImageView?>(R.id.ivDayIcon)

        tvDayNameThu = dayThu!!.findViewById<TextView?>(R.id.tvDayName)
        tvDayTempThu = dayThu!!.findViewById<TextView?>(R.id.tvDayTemp)
        ivDayIconThu = dayThu!!.findViewById<ImageView?>(R.id.ivDayIcon)

        tvDayNameSpt = daySpt!!.findViewById<TextView?>(R.id.tvDayName)
        tvDayTempSpt = daySpt!!.findViewById<TextView?>(R.id.tvDayTemp)
        ivDayIconSpt = daySpt!!.findViewById<ImageView?>(R.id.ivDayIcon)
    }

    private fun setupClickListeners() { // Day/Mode Toggle
        btnDay!!.setOnClickListener(View.OnClickListener { v : View? ->
            btnDay!!.setBackgroundResource(R.drawable.toggle_active)
            btnMode!!.setBackgroundResource(R.drawable.toggle_inactive)
            btnDay!!.setTextColor(getResources().getColor(android.R.color.black))
            btnMode!!.setTextColor(getResources().getColor(android.R.color.white))
        })

        btnMode!!.setOnClickListener(View.OnClickListener { v : View? ->
            btnMode!!.setBackgroundResource(R.drawable.toggle_active)
            btnDay!!.setBackgroundResource(R.drawable.toggle_inactive)
            btnMode!!.setTextColor(getResources().getColor(android.R.color.black))
            btnDay!!.setTextColor(getResources().getColor(android.R.color.white))
        })

        // Location Toggle
        btnAparic!!.setOnClickListener(View.OnClickListener { v : View? ->
            btnAparic!!.setTextColor(getResources().getColor(android.R.color.white))
            btnHeather!!.setTextColor(getResources().getColor(android.R.color.darker_gray))
            viewModel!!.changeLocation("Aparic")
        })

        btnHeather!!.setOnClickListener(View.OnClickListener { v : View? ->
            btnHeather!!.setTextColor(getResources().getColor(android.R.color.white))
            btnAparic!!.setTextColor(getResources().getColor(android.R.color.darker_gray))
            viewModel!!.changeLocation("Heather")
        })

        // Time Period Toggles
        btnSart!!.setOnClickListener(View.OnClickListener { v : View? -> updateTimePeriod(btnSart!!) })
        btnMop!!.setOnClickListener(View.OnClickListener { v : View? -> updateTimePeriod(btnMop!!) })
        btnNight!!.setOnClickListener(View.OnClickListener { v : View? -> updateTimePeriod(btnNight!!) })
    }

    private fun updateTimePeriod(selected : TextView) { // Reset all
        btnSart!!.setBackgroundResource(R.drawable.time_toggle_inactive)
        btnMop!!.setBackgroundResource(R.drawable.time_toggle_inactive)
        btnNight!!.setBackgroundResource(R.drawable.time_toggle_inactive)

        // Set selected
        selected.setBackgroundResource(R.drawable.time_toggle_active)
    }

    private fun observeWeatherData() {
        viewModel!!.weatherData.observe(this , Observer { resource : Resource<Weather> ->

            if (resource is Resource.Loading<*>) { // Show loading indicator
                showLoading(true)
            } else if (resource is Resource.Success<*>) {
                showLoading(false)
                val weather = (resource as Resource.Success<Weather?>).data
                if (weather != null) {
                    updateUI(weather)
                }
            } else if (resource is Resource.Error<*>) {
                showLoading(false)
                val message = (resource as Resource.Error<Weather?>).message
                Toast.makeText(
                    this ,
                    "Error: " + message ,
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun updateUI(weather : Weather) { // Update current time
        tvTime!!.setText(weather.time)

        // Update current weather
        tvCurrentTemp!!.setText(weather.currentTemp)
        ivWeatherIcon!!.setImageResource(weather.weatherIcon)

        // Update humidity info
        tvHumidity!!.setText(weather.humidityInfo.humidity)
        tvHumidityTime!!.setText(weather.humidityInfo.humidityTime)
        tvPerlsValue!!.setText(weather.humidityInfo.perlsValue)
        tvPerlsSecondValue!!.setText(weather.humidityInfo.perlsSecondValue)

        // Update quick info
        tvQuickTemp1!!.setText(weather.quickInfo.temp1)
        tvQuickTemp2!!.setText(weather.quickInfo.temp2)
        tvQuickValue!!.setText(weather.quickInfo.value)

        // Update weekly forecast
        val forecast : MutableList<WeatherDay> = weather.weeklyForecast.toMutableList()
        if (forecast.size >= 4) {
            updateDayItem(
                tvDayNameWso!! ,
                tvDayTempWso!! ,
                ivDayIconWso!! ,
                forecast.get(0)!!
            )
            updateDayItem(
                tvDayNameTud!! ,
                tvDayTempTud!! ,
                ivDayIconTud!! ,
                forecast.get(1)!!
            )
            updateDayItem(
                tvDayNameThu!! ,
                tvDayTempThu!! ,
                ivDayIconThu!! ,
                forecast.get(2)!!
            )
            updateDayItem(
                tvDayNameSpt!! ,
                tvDayTempSpt!! ,
                ivDayIconSpt!! ,
                forecast.get(3)!!
            )
        }
    }

    private fun updateDayItem(
        dayName : TextView ,
        dayTemp : TextView ,
        dayIcon : ImageView ,
        day : WeatherDay ,
    ) {
        dayName.setText(day.dayName)
        dayTemp.setText(day.temperature)
        dayIcon.setImageResource(day.weatherIcon)
    }

    private fun showLoading(isLoading : Boolean) { // Implement loading indicator
        // You can show/hide a ProgressBar here
    }
}