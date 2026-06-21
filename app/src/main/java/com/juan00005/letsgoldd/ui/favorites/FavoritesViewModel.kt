package com.juan00005.letsgoldd.ui.favorites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.letsgoldd.data.db.AppDatabase
import com.juan00005.letsgoldd.data.db.FavoriteGold
import com.juan00005.letsgoldd.data.model.GoldItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val favoriteDao = AppDatabase.getDatabase(application).favoriteDao()

    val favorites: StateFlow<List<FavoriteGold>> = favoriteDao.getAllFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleFavorite(item: GoldItem, isCurrentlyFavorite: Boolean) {
        viewModelScope.launch {
            if (isCurrentlyFavorite) {
                favoriteDao.deleteByTitle(item.title)
            } else {
                favoriteDao.insertFavorite(
                    FavoriteGold(
                        title = item.title,
                        buy = item.buy,
                        sell = item.sell,
                        weight = item.weight,
                        unit = item.unit,
                        materialType = TODO(),
                        timestamp = TODO()
                    )
                )
            }
        }
    }

    fun isFavorite(title: String) = favoriteDao.isFavorite(title)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
}
