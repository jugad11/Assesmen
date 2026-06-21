package com.juan00005.fittrack.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.fittrack.database.KesehatanDao
import com.juan00005.fittrack.model.Kesehatan
import com.juan00005.fittrack.util.SettingsDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(dao: KesehatanDao, private val dataStore: SettingsDataStore) : ViewModel() {
    val data: StateFlow<List<Kesehatan>> = dao.getAllData().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val isListLayout: StateFlow<Boolean> = dataStore.layoutFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = true
    )

    fun toggleLayout() {
        viewModelScope.launch {
            dataStore.saveLayout(!isListLayout.value)
        }
    }
}
