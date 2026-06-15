package com.example.proyectomoviles

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.proyectomoviles.databinding.ActivityMainBinding
import com.example.proyectomoviles.model.Contacto
import com.example.proyectomoviles.repositories.ContactoRepository
import com.example.proyectomoviles.viewmodel.ContactoViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: ContactoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = MyApplication.getDatabase(this)
        val repository = ContactoRepository(db.contactoDao())
        viewModel = ContactoViewModel(repository)
        viewModel.cargarContactos()

        binding.btnInsertar.setOnClickListener {
            val nombre = binding.ettNombre.text.toString()
            val telefono = binding.ettTelefono.text.toString()
            val correo = binding.ettCorreo.text.toString()

            if (nombre.isNotEmpty() && telefono.isNotEmpty() && correo.isNotEmpty()) {
                val contacto = Contacto(nombre = nombre, telefono = telefono, correo = correo)
                lifecycleScope.launch {
                    repository.addContacto(contacto)
                    viewModel.cargarContactos()
                }
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.contactos.collect { lista ->
                    if (lista.isEmpty()) {
                        binding.tvwLista.text = "No hay contactos registrados"
                    } else {
                        val stringBuilder = StringBuilder()
                        lista.forEach { contacto ->
                            stringBuilder.append("ID: ${contacto.id} | Nombre: ${contacto.nombre} | Tel: ${contacto.telefono} | Correo: ${contacto.correo}\n")
                        }
                        binding.tvwLista.text = stringBuilder.toString()
                    }
                }
            }
        }
    }
}