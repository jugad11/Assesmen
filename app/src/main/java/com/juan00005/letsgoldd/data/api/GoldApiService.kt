package com.juan00005.letsgoldd.data.api

import com.juan00005.letsgoldd.data.model.GoldApiResponse
import com.juan00005.letsgoldd.data.model.GoldPriceResponse
import retrofit2.http.GET

interface GoldApiService {
    @GET("v1/spot/gold")
    suspend fun getGoldPrice(): GoldApiResponse

    companion object {
        const val BASE_URL =
            "https://api.metals.live/"
    }
}
