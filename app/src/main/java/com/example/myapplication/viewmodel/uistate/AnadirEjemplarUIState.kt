package com.example.myapplication.viewmodel.uistate

data class AnadirEjemplarUIState(
    val codigo: String = "",
    val observaciones: String = "",
    val cargando: Boolean = false,
    val error: String? = null,
    val errorRes: Int? = null,
    val creado: Boolean = false
)