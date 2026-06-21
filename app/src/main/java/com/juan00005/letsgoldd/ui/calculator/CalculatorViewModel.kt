package com.juan00005.letsgoldd.ui.calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalculatorViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState = _uiState.asStateFlow()

    fun onWeightChange(weight: String) {
        val cleanWeight = weight.replace(",", ".")
        val weightDouble = cleanWeight.toDoubleOrNull() ?: 0.0
        _uiState.update { it.copy(weightInput = weight, weight = weightDouble) }
        calculate()
    }

    fun setPricePerGram(price: Long) {
        _uiState.update { it.copy(pricePerGram = price) }
        calculate()
    }

    private fun calculate() {
        val total = (_uiState.value.weight * _uiState.value.pricePerGram).toLong()
        _uiState.update { it.copy(totalIdr = total) }
    }
}

data class CalculatorUiState(
    val weightInput: String = "",
    val weight: Double = 0.0,
    val pricePerGram: Long = 0,
    val totalIdr: Long = 0
)
