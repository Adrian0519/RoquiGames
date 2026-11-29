package com.example.myapplication.viewmodel.uistate

import androidx.annotation.StringRes
import com.example.myapplication.data.model.Juego

data class CatalogoUIState(
    val busqueda: String = "",
    val juegos: List<Juego> = emptyList(),
    val plataformas: List<String> = emptyList(),
    val generos: List<String> = emptyList(),
    val plataformasMarcadas: Set<String> = emptySet(),
    val generosMarcados: Set<String> = emptySet(),
    val modalidad: String? = null,
    val precioMax: String = "",
    // Hoja abierta: "plataforma", "genero", "modalidad" o null si no hay ninguna
    val filtroAbierto: String? = null,
    val cargando: Boolean = false,
    val error: String? = null,
    @StringRes val errorRes: Int? = null
)