package com.example.cuidapet.domain.model

data class Mascota(
    val id: String = "",
    val nombre: String = "",
    val descripcion: String = "",
    val tipo: String = "",
    val fotoUrl: String = "",
    val disponible: Boolean = true,
    val latitud: Double? = null,
    val longitud: Double? = null
)
