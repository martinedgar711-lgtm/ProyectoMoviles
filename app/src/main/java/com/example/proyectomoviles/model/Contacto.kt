package com.example.proyectomoviles.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contactos_table")
data class Contacto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val correo: String
)