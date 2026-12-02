package com.example.myapplication.data

import androidx.compose.runtime.mutableStateListOf
import com.example.myapplication.data.model.LineaCarrito
import com.example.myapplication.data.model.LineaPedidoDTO
import com.example.myapplication.data.model.MostrarVideojuegoDTO
import com.example.myapplication.data.model.urlImagen

// Carrito compartido: la ficha añade y la pantalla del carrito enseña (igual que Sesion)
object Carrito {

    // Lista "observable": si cambia, Compose repinta las pantallas que la usan
    val lineas = mutableStateListOf<LineaCarrito>()

    private var siguienteId = 1

    fun anadir(juego: MostrarVideojuegoDTO, tipo: String) {
        val precio = if (tipo == "ALQUILER") juego.precioAlquiler else juego.precioCompra
        if (precio == null) return

        lineas.add(
            LineaCarrito(
                idLinea = siguienteId++,
                idVideojuego = juego.idVideojuego,
                titulo = juego.titulo,
                plataforma = juego.plataforma,
                imagen = urlImagen(juego.imagen),
                tipo = tipo,
                precio = precio
            )
        )
    }

    fun quitar(idLinea: Int) {
        lineas.removeAll { it.idLinea == idLinea }
    }

    // Mínimo 1 día
    fun cambiarDias(idLinea: Int, dias: Int) {
        if (dias < 1) return
        val posicion = lineas.indexOfFirst { it.idLinea == idLinea }
        if (posicion >= 0) {
            lineas[posicion] = lineas[posicion].copy(dias = dias)
        }
    }

    fun total(): Double = lineas.sumOf {
        if (it.tipo == "ALQUILER") it.precio * it.dias else it.precio
    }

    fun lineasParaPedido(): List<LineaPedidoDTO> = lineas.map {
        LineaPedidoDTO(
            idVideojuego = it.idVideojuego,
            tipo = it.tipo,
            dias = if (it.tipo == "ALQUILER") it.dias else null
        )
    }

    fun vaciar() {
        lineas.clear()
        siguienteId = 1
    }
}