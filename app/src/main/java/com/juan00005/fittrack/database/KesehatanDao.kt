package com.juan00005.fittrack.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Query
import com.juan00005.fittrack.model.Kesehatan
import kotlinx.coroutines.flow.Flow

@Dao
interface KesehatanDao {
    @Query("SELECT * FROM kesehatan ORDER BY id DESC")
    fun getAllData(): Flow<List<Kesehatan>>

    @Query("SELECT * FROM kesehatan WHERE id = :id")
    suspend fun getDataById(id: Long): Kesehatan?

    @Insert
    suspend fun insert(kesehatan: Kesehatan)

    @Update
    suspend fun update(kesehatan: Kesehatan)

    @Query("DELETE FROM kesehatan WHERE id = :id")
    suspend fun deleteById(id: Long)
}
