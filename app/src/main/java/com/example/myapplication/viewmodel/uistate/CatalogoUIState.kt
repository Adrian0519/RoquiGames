package com.example.myapplication.viewmodel.uistate

import androidx.annotation.StringRes
import com.example.myapplication.data.model.Juego

data class CatalogoUIState(
    val busqueda: String = "",
    val juegos: List<Juego> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    @StringRes val errorRes: Int? = null
)