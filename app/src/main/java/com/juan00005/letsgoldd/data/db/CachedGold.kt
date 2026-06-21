package com.juan00005.letsgoldd.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gold_cache")
data class CachedGold(
    @PrimaryKey val title: String,
    val buy: Long,
    val sell: Long,
    val weight: Double,
    val unit: String
)
