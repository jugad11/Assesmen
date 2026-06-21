package com.juan00005.fittrack.screen


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.fittrack.database.MahasiswaDao
import com.juan00005.fittrack.model.Mahasiswa
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MainViewModel(dao: MahasiswaDao) : ViewModel() {
    val data: StateFlow<List<Mahasiswa>> = dao.getAllMahasiswa().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
}