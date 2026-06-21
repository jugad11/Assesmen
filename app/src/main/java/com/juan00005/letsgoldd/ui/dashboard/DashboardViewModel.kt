package com.juan00005.letsgoldd.ui.dashboard

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.letsgoldd.data.api.RetrofitClient
import com.juan00005.letsgoldd.data.db.AppDatabase
import com.juan00005.letsgoldd.data.model.GoldItem
import com.juan00005.letsgoldd.data.repository.GoldRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DashboardViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = GoldRepository(RetrofitClient.goldApiService, database.goldCacheDao())
    
    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    init {
        fetchGoldPrices()
    }

    fun fetchGoldPrices() {
        viewModelScope.launch {
            _isRefreshing.value = true
            repository.getGoldPrices().collect { result ->
                result.fold(
                    onSuccess = { items ->
                        _uiState.value = DashboardUiState.Success(items)
                    },
                    onFailure = { error ->
                        _uiState.value = DashboardUiState.Error(error.message ?: "Unknown error")
                    }
                )
                _isRefreshing.value = false
            }
        }
    }
}

sealed interface DashboardUiState {
    data object Loading : DashboardUiState
    data class Success(val items: List<GoldItem>) : DashboardUiState
    data class Error(val message: String) : DashboardUiState
}
