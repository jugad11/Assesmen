package com.juan00005.letsgoldd.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_gold")
data class FavoriteGold(
    @PrimaryKey val title: String,
    val buy: Long,
    val sell: Long,
    val weight: Double,
    val unit: String,
    val materialType: String,
    val timestamp: Long = System.currentTimeMillis()
)
