package com.example.myapplication.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.myapplication.data.model.LoginRespuestaDTO

object Sesion {

    var usuario by mutableStateOf<LoginRespuestaDTO?>(null)
        private set

    val token: String?
        get() = usuario?.token

    fun iniciar(datos: LoginRespuestaDTO) {
        usuario = datos
        Carrito.cargarDe(datos.idUsuario)
    }

    fun cerrar() {
        usuario = null
        Carrito.olvidar()
    }

    val esCliente: Boolean
        get() = usuario?.rol == "CLIENTE"

    val esPersonal: Boolean
        get() = usuario?.rol == "EMPLEADO" || usuario?.rol == "ADMIN"
    val esAdmin: Boolean
        get() = usuario?.rol == "ADMIN"
}