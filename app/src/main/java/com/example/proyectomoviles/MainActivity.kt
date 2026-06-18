package com.example.proyectomoviles

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.proyectomoviles.databinding.ActivityMainBinding
import com.example.proyectomoviles.model.Contacto
import com.example.proyectomoviles.repositories.ContactoRepository
import com.example.proyectomoviles.viewmodel.ContactoViewModel
import kotlinx.coroutines.launch
import androidx.appcompat.app.AlertDialog
import android.widget.EditText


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

        binding.ettNombre.text?.clear()
        binding.ettTelefono.text?.clear()
        binding.ettCorreo.text?.clear()

        binding.btnInsertar.setOnClickListener {
            val nombre = binding.ettNombre.text.toString()
            val telefono = binding.ettTelefono.text.toString()
            val correo = binding.ettCorreo.text.toString()

            if (nombre.isNotEmpty() && telefono.isNotEmpty() && correo.isNotEmpty()) {
                val contacto = Contacto(nombre = nombre, telefono = telefono, correo = correo)
                lifecycleScope.launch {
                    repository.addContacto(contacto)
                    viewModel.cargarContactos()

                    binding.ettNombre.text?.clear()
                    binding.ettTelefono.text?.clear()
                    binding.ettCorreo.text?.clear()
                }
            } else {
                Toast.makeText( this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnEliminar.setOnClickListener {
            val input = EditText(this)
            input.hint = "Ingrese ID del contacto"

            AlertDialog.Builder(this)
                .setTitle("Eliminar Contacto")
                .setMessage("Escriba el ID que desea eliminar")
                .setView(input)
                .setPositiveButton("Eliminar") { _, _ ->
                    val id = input.text.toString().toIntOrNull()

                    if (id != null) {
                        viewModel.eliminarContacto(id)
                        Toast.makeText(this, "Contacto eliminado", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, "ID invalido", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.contactos.collect { lista ->
                    if (lista.isEmpty()) {
                        binding.tvwLista.text = "No hay contactos registrados"
                    } else {
                        val stringBuilder = StringBuilder()
                        lista.forEach { contacto ->
                            stringBuilder.append(
                                """ 
                                _______________________________    
                                ID: ${contacto.id}
                                Nombre: ${contacto.nombre}
                                Telefono: ${contacto.telefono}
                                Correo: ${contacto.correo} 
                                ________________________________
                                 
                                """.trimIndent())
                        }
                        binding.tvwLista.text = stringBuilder.toString()
                    }
                }
            }
        }
    }
}