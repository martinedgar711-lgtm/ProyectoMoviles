package com.example.proyectomoviles

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.proyectomoviles.db.AppDatabase

class MyApplication : Application() {
    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "contactos-db"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}