package com.example.myapplication.navegacion

object Routes {
    const val INICIO = "inicio"
    const val CATALOGO = "catalogo"
    const val CARRITO = "carrito"
    const val PERFIL = "perfil"
    const val REGISTRO = "registro"
    const val DETALLE = "detalle/{id}"
    const val CREAR_JUEGO = "crear_juego"
    fun detalle(id: Int) = "detalle/$id"
}