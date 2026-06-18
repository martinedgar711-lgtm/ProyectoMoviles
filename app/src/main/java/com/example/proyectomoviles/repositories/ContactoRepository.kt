package com.example.proyectomoviles.repositories

import com.example.proyectomoviles.dao.ContactoDao
import com.example.proyectomoviles.model.Contacto

class ContactoRepository(private val contactoDao: ContactoDao) {
    suspend fun addContacto(contacto: Contacto) = contactoDao.insertContacto(contacto)
    suspend fun getAllContactos() = contactoDao.obtenerContactos()

    suspend fun deleteContacto(id: Int) = contactoDao.eliminarContacto(id)
}