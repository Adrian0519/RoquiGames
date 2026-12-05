package com.example.myapplication.data

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.myapplication.data.model.LineaCarrito
import com.example.myapplication.data.model.LineaPedidoDTO
import com.example.myapplication.data.model.MostrarVideojuegoDTO
import com.example.myapplication.data.model.urlImagen
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.datastore.preferences.core.Preferences


object Carrito {

    val lineas = mutableStateListOf<LineaCarrito>()

    private var siguienteId = 1

    private var almacen: DataStore<Preferences>? = null

    // Hilo aparte para leer y escribir en el móvil sin bloquear la pantalla
    private val scope = CoroutineScope(Dispatchers.IO)

    // Clave del usuario que ha iniciado sesión: "carrito_1", "carrito_2"... (null si no hay nadie)
    private var clave: Preferences.Key<String>? = null

    fun iniciar(context: Context) {
        if (almacen != null) return
        almacen = context.applicationContext.almacen
    }

    fun cargarDe(idUsuario: Int) {
        val cajon = almacen ?: return
        val claveUsuario = stringPreferencesKey("carrito_$idUsuario")
        clave = claveUsuario
        lineas.clear()
        siguienteId = 1

        scope.launch {
            val json = cajon.data.first()[claveUsuario] ?: return@launch
            val tipo = object : TypeToken<List<LineaCarrito>>() {}.type
            val guardadas: List<LineaCarrito> = Gson().fromJson(json, tipo)

            withContext(Dispatchers.Main) {
                lineas.clear()
                lineas.addAll(guardadas)
                siguienteId = (guardadas.maxOfOrNull { it.idLinea } ?: 0) + 1
            }
        }
    }

    fun olvidar() {
        clave = null
        lineas.clear()
        siguienteId = 1
    }

    private fun guardar() {
        val cajon = almacen ?: return
        val claveUsuario = clave ?: return
        val json = Gson().toJson(lineas.toList())
        scope.launch {
            cajon.edit { it[claveUsuario] = json }
        }
    }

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
        guardar()
    }

    fun quitar(idLinea: Int) {
        lineas.removeAll { it.idLinea == idLinea }
        guardar()
    }

    fun cambiarDias(idLinea: Int, dias: Int) {
        if (dias < 1) return
        val posicion = lineas.indexOfFirst { it.idLinea == idLinea }
        if (posicion >= 0) {
            lineas[posicion] = lineas[posicion].copy(dias = dias)
            guardar()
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
        guardar()
    }
}