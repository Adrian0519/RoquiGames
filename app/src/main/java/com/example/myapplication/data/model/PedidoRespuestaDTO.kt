package com.example.myapplication.data.model

data class PedidoRespuestaDTO(
    val idPedido: Int,
    val fecha: String,         // la API manda la fecha como texto
    val estado: String,
    val importeTotal: Double,
    val lineas: List<LineaPedidoRespuestaDTO>
)