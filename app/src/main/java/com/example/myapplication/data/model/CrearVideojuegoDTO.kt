package com.example.myapplication.data.model

data class CrearVideojuegoDTO(
    val codigoProducto: String,
    val titulo: String,
    val descripcion: String?,
    val anioLanzamiento: Int?,
    val plataforma: String,
    val precioCompra: Double?,
    val precioAlquiler: Double?,
    val disponibleCompra: Boolean,
    val disponibleAlquiler: Boolean,
    val generos: List<String>
)