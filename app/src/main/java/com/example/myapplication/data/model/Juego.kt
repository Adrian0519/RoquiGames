package com.example.myapplication.data.model

data class Juego(

    val titulo: String,
    val plataforma: String,
    val precioCompra: String,
    val precioAlquiler: String?,
    val id: Int = 0,
    val imagen: String? = null,
    val agotado: Boolean = false
)
