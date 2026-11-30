package com.example.myapplication.viewmodel.uistate

import androidx.annotation.StringRes
import com.example.myapplication.data.model.Juego


data class InicioUIState(
    val cargando: Boolean = true,
    val error: String? = null,
    val destacado: Juego? = null,
    val recienLlegados: List<Juego> = emptyList(),
    @StringRes val errorRes: Int? = null
)