package com.example.proyectomoviles.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.proyectomoviles.model.Contacto

@Dao interface ContactoDao {
    @Insert suspend fun insertContacto(contacto: Contacto)
    @Query("SELECT * FROM contactos_table")
    suspend fun obtenerContactos(): List<Contacto>

    @Query("DELETE FROM contactos_table WHERE id = :id")
    suspend fun eliminarContacto(id: Int)
}