package com.juan00005.letsgoldd.ui.inventory

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.letsgoldd.data.db.AppDatabase
import com.juan00005.letsgoldd.data.db.InventoryGold
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InventoryViewModel(application: Application) : AndroidViewModel(application) {
    private val inventoryDao = AppDatabase.getDatabase(application).inventoryDao()

    val inventoryList: StateFlow<List<InventoryGold>> = inventoryDao.getAllInventory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addItem(name: String, weight: Double, buyPrice: Long, imagePath: String?) {
        viewModelScope.launch {
            inventoryDao.insertItem(
                InventoryGold(name = name, weight = weight, buyPrice = buyPrice, imagePath = imagePath)
            )
        }
    }

    fun updateItem(item: InventoryGold) {
        viewModelScope.launch {
            inventoryDao.updateItem(item)
        }
    }

    fun deleteItem(item: InventoryGold) {
        viewModelScope.launch {
            inventoryDao.deleteItem(item)
        }
    }
}
