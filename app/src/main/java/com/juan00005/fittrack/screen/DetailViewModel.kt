package com.juan00005.fittrack.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.fittrack.database.MahasiswaDao
import com.juan00005.fittrack.model.Mahasiswa
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailViewModel(private val dao: MahasiswaDao) : ViewModel() {
    suspend fun getMahasiswa(id: Long): Mahasiswa? {
        return dao.getMahasiswaById(id)
    }
    fun insert(nama: String, nim: String, kelas: String) {
        val mahasiswa = Mahasiswa(nama = nama, nim = nim, kelas = kelas)
        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(mahasiswa)
        }
    }
    fun update(id: Long, nama: String, nim: String, kelas: String) {
        val mahasiswa = Mahasiswa(id = id, nama = nama, nim = nim, kelas = kelas)
        viewModelScope.launch(Dispatchers.IO) {
            dao.update(mahasiswa)
        }
    }
    fun delete(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteById(id)
        }
    }
}