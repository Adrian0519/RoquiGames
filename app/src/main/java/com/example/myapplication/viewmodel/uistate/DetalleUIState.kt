package com.example.myapplication.viewmodel.uistate

import androidx.annotation.StringRes
import com.example.myapplication.data.model.MostrarVideojuegoDTO

data class DetalleUIState(
    val juego: MostrarVideojuegoDTO? = null,
    val cargando: Boolean = true,
    val error: String? = null,
    @StringRes val errorRes: Int? = null
)