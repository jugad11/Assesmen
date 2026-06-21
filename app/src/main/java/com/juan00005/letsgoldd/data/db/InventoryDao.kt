package com.juan00005.letsgoldd.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface InventoryDao {
    @Query("SELECT * FROM inventory_gold ORDER BY timestamp DESC")
    fun getAllInventory(): Flow<List<InventoryGold>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: InventoryGold)

    @Update
    suspend fun updateItem(item: InventoryGold)

    @Delete
    suspend fun deleteItem(item: InventoryGold)
}
