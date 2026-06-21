package com.juan00005.fittrack.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.fittrack.database.KesehatanDao
import com.juan00005.fittrack.model.Kesehatan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailViewModel(private val dao: KesehatanDao) : ViewModel() {
    suspend fun getKesehatan(id: Long): Kesehatan? {
        return dao.getDataById(id)
    }

    fun insert(nama: String, berat: Float, usia: Int, gender: String) {
        val data = Kesehatan(nama = nama, berat = berat, usia = usia, gender = gender)
        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(data)
        }
    }

    fun update(id: Long, nama: String, berat: Float, usia: Int, gender: String) {
        val data = Kesehatan(id = id, nama = nama, berat = berat, usia = usia, gender = gender)
        viewModelScope.launch(Dispatchers.IO) {
            dao.update(data)
        }
    }

    fun delete(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteById(id)
        }
    }
}
