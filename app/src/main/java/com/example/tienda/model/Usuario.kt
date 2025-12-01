package com.example.tienda.model
//Hecho por galio
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val correo: String,
    val contrasenaHash: String,
    val telefono: String?,
    val direccion: String?,
    val fechaCreacion: Long = System.currentTimeMillis(), // Fecha de registro
    @Ignore val errores: ErroresUsuario = ErroresUsuario()
) {
    constructor(
        id: Int,
        nombre: String,
        correo: String,
        contrasenaHash: String,
        telefono: String?,
        direccion: String?,
        fechaCreacion: Long
    ) : this(id, nombre, correo, contrasenaHash, telefono, direccion, fechaCreacion, ErroresUsuario())
}
