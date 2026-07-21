package com.radman2222.dong.data.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: DongDatabase? = null

    fun getDatabase(context: Context): DongDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                DongDatabase::class.java,
                "dong_database"
            )
                .fallbackToDestructiveMigration(false)
                .build()

            INSTANCE = instance
            instance
        }
    }
}