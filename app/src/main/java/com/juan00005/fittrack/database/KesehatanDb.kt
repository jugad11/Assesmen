package com.juan00005.fittrack.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.juan00005.fittrack.model.Kesehatan

@Database(entities = [Kesehatan::class], version = 1, exportSchema = false)
abstract class KesehatanDb : RoomDatabase() {
    abstract val dao: KesehatanDao

    companion object {
        @Volatile
        private var INSTANCE: KesehatanDb? = null

        fun getInstance(context: Context): KesehatanDb {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        KesehatanDb::class.java,
                        "kesehatan.db"
                    ).build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}
