package com.juan00005.letsgoldd.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface GoldCacheDao {
    @Query("SELECT * FROM gold_cache")
    fun getAllCached(): Flow<List<CachedGold>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<CachedGold>)

    @Query("DELETE FROM gold_cache")
    suspend fun clearAll()
}
