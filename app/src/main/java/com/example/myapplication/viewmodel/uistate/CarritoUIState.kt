package com.example.myapplication.viewmodel.uistate

import androidx.annotation.StringRes
import com.example.myapplication.data.model.PedidoRespuestaDTO

    data class CarritoUIState(
        val pedidoHecho: PedidoRespuestaDTO? = null,
        val cargando: Boolean = false,
        val error: String? = null,
        @StringRes val errorRes: Int? = null
    )
