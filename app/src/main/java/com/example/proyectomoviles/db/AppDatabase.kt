package com.example.proyectomoviles.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.proyectomoviles.dao.ContactoDao
import com.example.proyectomoviles.model.Contacto

@Database(entities = [Contacto::class], version = 1) abstract class AppDatabase : RoomDatabase() {
    abstract fun contactoDao(): ContactoDao
}