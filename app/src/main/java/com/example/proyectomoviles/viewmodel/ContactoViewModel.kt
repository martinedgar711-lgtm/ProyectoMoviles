package com.example.proyectomoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectomoviles.model.Contacto
import com.example.proyectomoviles.repositories.ContactoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class ContactoViewModel(
    private val repository: ContactoRepository
) : ViewModel() {
    private val _contactos = MutableStateFlow<List<Contacto>>(emptyList())
    val contactos = _contactos

    fun cargarContactos() {
        viewModelScope.launch {
            _contactos.value = repository.getAllContactos()
        }
    }

    fun eliminarContacto(id: Int) {
        viewModelScope.launch {
            repository.deleteContacto(id)
            cargarContactos()
        }
    }
}