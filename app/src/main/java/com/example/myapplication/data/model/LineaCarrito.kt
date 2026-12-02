package com.example.myapplication.data.model

data class LineaCarrito(
    val idLinea: Int,
    val idVideojuego: Int,
    val titulo: String,
    val plataforma: String,
    val imagen: String?,
    val tipo: String,
    val precio: Double,
    val dias: Int = 7
)