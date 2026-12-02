package com.example.myapplication.data.model

data class LineaPedidoDTO(
    val idVideojuego: Int,
    val tipo: String,
    val dias: Int? = null      // solo en alquiler
)