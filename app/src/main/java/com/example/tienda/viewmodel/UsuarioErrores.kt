package com.example.tienda.viewmodel

data class UsuarioErrores (
    val nombre: String? = null,
    val correo: String? = null,
    val contrasenaHash: String? = null,
    val telefono: String? = null,
    val direccion: String? = null
)