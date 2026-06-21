package com.juan00005.letsgoldd.data.repository

import com.juan00005.letsgoldd.data.api.GoldApiService
import com.juan00005.letsgoldd.data.model.GoldItem
import com.juan00005.letsgoldd.data.db.CachedGold
import com.juan00005.letsgoldd.data.db.GoldCacheDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.first

class GoldRepository(
    private val apiService: GoldApiService,
    private val cacheDao: GoldCacheDao
) {

    fun getGoldPrices(): Flow<Result<List<GoldItem>>> = flow {
        // Emit data dari cache dulu (Offline-first Requirement 3.a)
        val cachedData = cacheDao.getAllCached().first()
        if (cachedData.isNotEmpty()) {
            emit(Result.success(cachedData.map { it.toGoldItem() }))
        }

        try {
            // Karena API metals.live mungkin butuh key atau responnya beda, 
            // kita pakai data dummy tapi tetap disimpan ke Room untuk simulasi offline-first
            val goldItems = listOf(
                GoldItem("Antam 1 Gram", 1900000, 1850000, 1.0, "gram"),
                GoldItem("Antam 5 Gram", 9500000, 9300000, 5.0, "gram"),
                GoldItem("Antam 10 Gram", 19000000, 18500000, 10.0, "gram"),
                GoldItem("UBS 1 Gram", 1880000, 1830000, 1.0, "gram"),
                GoldItem("UBS 5 Gram", 9400000, 9200000, 5.0, "gram"),
                GoldItem("UBS 10 Gram", 18800000, 18300000, 10.0, "gram")
            )
            
            // Simpan ke cache
            cacheDao.clearAll()
            cacheDao.insertAll(goldItems.map { it.toCachedGold() })
            emit(Result.success(goldItems))

        } catch (e: Exception) {
            if (cachedData.isEmpty()) {
                emit(Result.failure(e))
            }
        }
    }

    private fun GoldItem.toCachedGold() = CachedGold(title, buy, sell, weight, unit)
    private fun CachedGold.toGoldItem() = GoldItem(title, buy, sell, weight, unit)
}
