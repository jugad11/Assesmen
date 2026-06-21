package com.juan00005.letsgoldd.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorite_gold ORDER BY timestamp DESC")
    fun getAllFavorites(): Flow<List<FavoriteGold>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteGold)

    @Delete
    suspend fun deleteFavorite(favorite: FavoriteGold)

    @Query("SELECT EXISTS(SELECT * FROM favorite_gold WHERE title = :title)")
    fun isFavorite(title: String): Flow<Boolean>

    @Query("DELETE FROM favorite_gold WHERE title = :title")
    suspend fun deleteByTitle(title: String)
}
