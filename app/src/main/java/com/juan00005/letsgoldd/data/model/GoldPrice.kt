package com.juan00005.letsgoldd.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@JsonClass(generateAdapter = true)
data class GoldApiResponse(
    @Json(name = "data")
    val data: List<GoldItem>
)
@Parcelize
@JsonClass(generateAdapter = true)
data class GoldItem(
    @Json(name = "title") val title: String,
    @Json(name = "buy") val buy: Long,
    @Json(name = "sell") val sell: Long,
    @Json(name = "weight") val weight: Double,
    @Json(name = "unit") val unit: String
) : Parcelable