package com.example.tienda.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tienda.model.Usuario
import com.example.tienda.repository.UsuarioRepository
import com.example.tienda.viewmodel.UsuarioErrores
import com.example.tienda.viewmodel.UsuarioUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UsuarioViewModel(private val repository: UsuarioRepository) : ViewModel() {
    private val _estado = MutableStateFlow(UsuarioUIState())

    val estado: StateFlow<UsuarioUIState> = _estado

    fun onNombreChange (valor : String) {
        _estado.update { it.copy(nombre = valor, errores = it.errores.copy(nombre = null)) }
    }
    fun onCorreoChange (valor : String) {
        _estado.update { it.copy(correo = valor, errores = it.errores.copy(correo = null)) }
    }

    fun onContrasenaHashChange (valor : String) {
        _estado.update { it.copy(contrasenaHash = valor, errores = it.errores.copy(contrasenaHash = null)) }
    }

    fun onTelefonoChange (valor : String) {
        _estado.update { it.copy(telefono = valor, errores = it.errores.copy(telefono = null)) }
    }

    fun onDireccionChange (valor : String) {
        _estado.update { it.copy(direccion = valor, errores = it.errores.copy(direccion = null)) }
    }


    fun validarFormulario(): Boolean {
        val usuarioActual = _estado.value
        val errores = UsuarioErrores(
            nombre = if (usuarioActual.nombre.isBlank()) "NO PUEDE ESTAR VACÍO" else null,
            correo = if (!usuarioActual.correo.contains("@")) "CORREO INVÁLIDO" else null,
            contrasenaHash = if (usuarioActual.contrasenaHash.length < 8) "DEBE TENER AL MENOS 8 CARACTERES" else null
        )

        val hayErrores = listOfNotNull(
            errores.nombre,
            errores.correo,
            errores.contrasenaHash
        ).isNotEmpty()

        _estado.update { it.copy(errores = errores) }

        return !hayErrores

    }

    fun guardarUsuario() {
        val estadoActual = _estado.value
        if (validarFormulario()) {
            viewModelScope.launch {
                val nuevoUsuario = Usuario(
                    nombre = estadoActual.nombre,
                    correo = estadoActual.correo,
                    contrasenaHash = estadoActual.contrasenaHash,
                    telefono = estadoActual.telefono,
                    direccion = estadoActual.direccion
                )
                repository.insert(nuevoUsuario)
            }
        }
    }
}
