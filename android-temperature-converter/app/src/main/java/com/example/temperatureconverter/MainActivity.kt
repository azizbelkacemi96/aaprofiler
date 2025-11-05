package com.example.temperatureconverter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.temperatureconverter.databinding.ActivityMainBinding
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.temperatureInput.doAfterTextChanged {
            if (binding.temperatureInput.text?.isNotBlank() == true) {
                binding.temperatureInput.error = null
            }
        }

        binding.convertButton.setOnClickListener {
            val input = binding.temperatureInput.text?.toString()?.trim()
            if (input.isNullOrEmpty()) {
                binding.temperatureInput.error = getString(R.string.input_empty_error)
                return@setOnClickListener
            }

            val value = input.toDoubleOrNull()
            if (value == null) {
                binding.temperatureInput.error = getString(R.string.input_empty_error)
                return@setOnClickListener
            }

            val (result, unit) = if (binding.toCelsius.isChecked) {
                convertFahrenheitToCelsius(value) to "°C"
            } else {
                convertCelsiusToFahrenheit(value) to "°F"
            }

            binding.resultText.text = getString(R.string.result_template, result, unit)
        }
    }

    private fun convertFahrenheitToCelsius(fahrenheit: Double): Double {
        val celsius = (fahrenheit - 32) * 5 / 9
        return (celsius * 100).roundToInt() / 100.0
    }

    private fun convertCelsiusToFahrenheit(celsius: Double): Double {
        val fahrenheit = (celsius * 9 / 5) + 32
        return (fahrenheit * 100).roundToInt() / 100.0
    }
}
