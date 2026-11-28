package com.example.myapplication.data.model

import com.google.gson.annotations.SerializedName
import java.util.Locale

data class MostrarVideojuegoDTO(
    @SerializedName("id_videojuego") val idVideojuego: Int,
    val titulo: String,
    val descripcion: String?,
    @SerializedName("anio_lanzamiento") val anioLanzamiento: Int?,
    val plataforma: String,
    @SerializedName("precio_compra") val precioCompra: Double?,
    @SerializedName("precio_alquiler") val precioAlquiler: Double?,
    @SerializedName("disponible_compra") val disponibleCompra: Boolean,
    @SerializedName("disponible_alquiler") val disponibleAlquiler: Boolean,
    val generos: List<String>,
    val imagen: String?
)

// Convierte el juego de la API en el Juego que usan las tarjetas
fun MostrarVideojuegoDTO.toJuego(): Juego {
    return Juego(
        titulo = titulo,
        plataforma = plataforma,
        precioCompra = formatearPrecio(precioCompra) ?: "—",
        precioAlquiler = if (disponibleAlquiler) formatearPrecio(precioAlquiler) else null
    )
}

private fun formatearPrecio(precio: Double?): String? {
    if (precio == null) return null
    return String.format(Locale.forLanguageTag("es-ES"), "%.2f €", precio)
}