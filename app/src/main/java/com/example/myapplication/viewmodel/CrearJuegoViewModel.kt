package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.R
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.model.CrearVideojuegoDTO
import com.example.myapplication.data.repository.VideojuegosRepository
import com.example.myapplication.viewmodel.uistate.CrearJuegoUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CrearJuegoViewModel : ViewModel() {

    private val repository = VideojuegosRepository()
    private val _uiState = MutableStateFlow(CrearJuegoUIState())
    val uiState: StateFlow<CrearJuegoUIState> = _uiState.asStateFlow()

    init {
        cargarOpciones()
    }

    fun cargarOpciones() {
        viewModelScope.launch {
            repository.listarPlataformas()
                .onSuccess { lista -> _uiState.update { it.copy(plataformas = lista) } }
            repository.listarGeneros()
                .onSuccess { lista -> _uiState.update { it.copy(generos = lista) } }
        }
    }

    fun cambiarCodigo(texto: String) = _uiState.update { it.copy(codigo = texto) }
    fun cambiarTitulo(texto: String) = _uiState.update { it.copy(titulo = texto) }
    fun cambiarDescripcion(texto: String) = _uiState.update { it.copy(descripcion = texto) }
    fun cambiarAnio(texto: String) = _uiState.update { it.copy(anio = texto) }
    fun cambiarPrecioCompra(texto: String) = _uiState.update { it.copy(precioCompra = texto) }
    fun cambiarPrecioAlquiler(texto: String) = _uiState.update { it.copy(precioAlquiler = texto) }

    fun elegirPlataforma(nombre: String) = _uiState.update { it.copy(plataforma = nombre) }

    fun alternarGenero(nombre: String) {
        _uiState.update {
            val marcados = if (nombre in it.generosMarcados) it.generosMarcados - nombre
            else it.generosMarcados + nombre
            it.copy(generosMarcados = marcados)
        }
    }

    fun cambiarDisponibleCompra(valor: Boolean) = _uiState.update { it.copy(disponibleCompra = valor) }
    fun cambiarDisponibleAlquiler(valor: Boolean) = _uiState.update { it.copy(disponibleAlquiler = valor) }

    fun elegirImagen(bytes: ByteArray, tipo: String) {
        _uiState.update { it.copy(imagenBytes = bytes, imagenTipo = tipo) }
    }

    fun crear() {
        val estado = _uiState.value

        if (estado.codigo.isBlank() || estado.titulo.isBlank() || estado.plataforma == null || estado.generosMarcados.isEmpty()) {
            _uiState.update { it.copy(errorRes = R.string.crear_error_vacios, error = null) }
            return
        }

        val precioCompra = estado.precioCompra.replace(',', '.').toDoubleOrNull()
        val precioAlquiler = estado.precioAlquiler.replace(',', '.').toDoubleOrNull()

        if ((estado.disponibleCompra && precioCompra == null) || (estado.disponibleAlquiler && precioAlquiler == null)) {
            _uiState.update { it.copy(errorRes = R.string.crear_error_precios, error = null) }
            return
        }

        val juego = CrearVideojuegoDTO(
            codigoProducto = estado.codigo.trim(),
            titulo = estado.titulo.trim(),
            descripcion = estado.descripcion.ifBlank { null },
            anioLanzamiento = estado.anio.toIntOrNull(),
            plataforma = estado.plataforma,
            precioCompra = precioCompra,
            precioAlquiler = precioAlquiler,
            disponibleCompra = estado.disponibleCompra,
            disponibleAlquiler = estado.disponibleAlquiler,
            generos = estado.generosMarcados.toList()
        )

        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null, errorRes = null) }
            repository.crear(juego)
                .onSuccess { juegoCreado ->
                    val actual = _uiState.value
                    if (actual.imagenBytes != null && actual.imagenTipo != null) {
                        repository.subirImagen(juegoCreado.idVideojuego, actual.imagenBytes, actual.imagenTipo)
                    }
                    _uiState.update { it.copy(cargando = false, creado = true) }
                }
                .onFailure { e ->
                    if (e is MensajeException) {
                        _uiState.update { it.copy(cargando = false, errorRes = e.mensaje) }
                    } else {
                        _uiState.update { it.copy(cargando = false, error = e.message) }
                    }
                }
        }
    }
}