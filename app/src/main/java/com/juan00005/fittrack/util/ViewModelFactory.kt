package com.juan00005.fittrack.util

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.juan00005.fittrack.database.KesehatanDb
import com.juan00005.fittrack.screen.MainViewModel
import com.juan00005.fittrack.screen.DetailViewModel

class ViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = KesehatanDb.getInstance(context)
        val dataStore = SettingsDataStore(context)
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(db.dao, dataStore) as T
        } else if (modelClass.isAssignableFrom(DetailViewModel::class.java)) {
            return DetailViewModel(db.dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
