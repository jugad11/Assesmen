package com.juan00005.fittrack.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kesehatan")
data class Kesehatan(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nama: String,
    val berat: Float,
    val usia: Int,
    val gender: String
)
