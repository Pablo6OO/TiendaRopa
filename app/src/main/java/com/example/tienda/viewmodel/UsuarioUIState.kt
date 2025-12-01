package com.example.tienda.viewmodel

import android.net.Uri

data class UsuarioUIState(
    val nombre: String = "",
    val correo: String = "",
    val contrasenaHash: String = "",
    val telefono: String = "",
    val direccion: String = "",
    val imagenUri: Uri? = null,
    val errores : UsuarioErrores = UsuarioErrores()
)