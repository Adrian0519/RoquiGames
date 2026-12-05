package com.example.myapplication.viewmodel.uistate

import androidx.annotation.StringRes

data class CrearJuegoUIState(
    val codigo: String = "",
    val titulo: String = "",
    val descripcion: String = "",
    val anio: String = "",
    val precioCompra: String = "",
    val precioAlquiler: String = "",
    val plataforma: String? = null,
    val generosMarcados: Set<String> = emptySet(),
    val disponibleCompra: Boolean = true,
    val disponibleAlquiler: Boolean = false,
    val plataformas: List<String> = emptyList(),
    val generos: List<String> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    val imagenBytes: ByteArray? = null,
    val imagenTipo: String? = null,
    @StringRes val errorRes: Int? = null,
    val creado: Boolean = false
)