package com.juan00005.fittrack.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import com.juan00005.fittrack.model.Mahasiswa
import kotlinx.coroutines.flow.Flow

@Dao
interface MahasiswaDao {
    @Query("SELECT * FROM mahasiswa ORDER BY id DESC")
    fun getAllMahasiswa(): Flow<List<Mahasiswa>>
    @Query("SELECT * FROM mahasiswa WHERE id = :id")
    suspend fun getMahasiswaById(id: Long): Mahasiswa?
    @Insert
    suspend fun insert(mahasiswa: Mahasiswa)
    @Update
    suspend fun update(mahasiswa: Mahasiswa)
    @Query("DELETE FROM mahasiswa WHERE id = :id")
    suspend fun deleteById(id: Long)
}