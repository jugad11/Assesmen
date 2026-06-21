package com.juan00005.letsgoldd.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "inventory_gold")
data class InventoryGold(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val weight: Double,
    val buyPrice: Long,
    val imagePath: String? = null, // Path file lokal (Requirement 2.d)
    val timestamp: Long = System.currentTimeMillis()
)
