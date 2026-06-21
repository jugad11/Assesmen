package com.juan00005.letsgoldd.data.repository

import com.juan00005.letsgoldd.data.api.GoldApiService
import com.juan00005.letsgoldd.data.model.GoldItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import com.juan00005.letsgoldd.data.model.GoldPriceResponse

class GoldRepository(private val apiService: GoldApiService) {

    fun getGoldPrices(): Flow<Result<List<GoldItem>>> = flow {
        try {
            val goldItems = listOf(

                //ANTAM
                GoldItem(
                    title = "Antam 1 Gram",
                    buy = 1900000,
                    sell = 1850000,
                    weight = 1.0,
                    unit = "gram"
                ),
                GoldItem(
                    title = "Antam 5 Gram",
                    buy = 9500000,
                    sell = 9300000,
                    weight = 5.0,
                    unit = "gram"
                ),
                GoldItem(
                    title = "Antam 10 Gram",
                    buy = 19000000,
                    sell = 18500000,
                    weight = 10.0,
                    unit = "gram"
                ),
                //UBS
                GoldItem(
                    title = "UBS 1 Gram",
                    buy = 1880000,
                    sell = 1830000,
                    weight = 1.0,
                    unit = "gram"
                ),
                GoldItem(
                    title = "UBS 5 Gram",
                    buy = 9400000,
                    sell = 9200000,
                    weight = 5.0,
                    unit = "gram"
                ),
                GoldItem( title = "UBS 10 Gram",
                    buy = 18800000,
                    sell = 18300000,
                    weight = 10.0,
                    unit = "gram"
                ),
                // GALERI24
                GoldItem(
                    title = "Galeri24 1 Gram",
                    buy = 1875000,
                    sell = 1825000,
                    weight = 1.0, unit = "gram"
                ),
                GoldItem(
                    title = "Galeri24 5 Gram",
                    buy = 9375000,
                    sell = 9150000,
                    weight = 5.0, unit = "gram"
                ), GoldItem(
                    title = "Galeri24 10 Gram",
                    buy = 18700000,
                    sell = 18400000,
                    weight = 10.0, unit = "gram"
                )
            )
            emit(Result.success(goldItems))
        } catch (e: Exception) {

            emit(Result.failure(e))
        }
    }
}
