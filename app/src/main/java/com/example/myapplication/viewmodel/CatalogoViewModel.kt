package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.model.toJuego
import com.example.myapplication.data.repository.VideojuegosRepository
import com.example.myapplication.viewmodel.uistate.CatalogoUIState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatalogoViewModel : ViewModel() {

    private val repository = VideojuegosRepository()
    private val _uiState = MutableStateFlow(CatalogoUIState())
    val uiState: StateFlow<CatalogoUIState> = _uiState.asStateFlow()

    private var busquedaJob: Job? = null

    init {
        cargarJuegos()
        cargarOpciones()
    }

    fun cambiarBusqueda(texto: String) {
        _uiState.update { it.copy(busqueda = texto) }
        busquedaJob?.cancel()
        busquedaJob = viewModelScope.launch {
            delay(400)
            cargarJuegos()
        }
    }

    fun cargarJuegos() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null, errorRes = null) }

            val titulo = _uiState.value.busqueda.ifBlank { null }

            val estado = _uiState.value
            repository.listar(
                titulo = titulo,
                plataformas = estado.plataformasMarcadas.toList().ifEmpty { null },
                generos = estado.generosMarcados.toList().ifEmpty { null },
                modalidad = estado.modalidad,
                precioMax = estado.precioMax.replace(',', '.').toDoubleOrNull()
            )
                .onSuccess { lista ->
                    _uiState.update { it.copy(cargando = false, juegos = lista.map { dto -> dto.toJuego() }) }
                }.onFailure { e ->
                    if (e is MensajeException) {
                        _uiState.update { it.copy(cargando = false, errorRes = e.mensaje) }
                    } else {
                        _uiState.update { it.copy(cargando = false, error = e.message) }
                    }
                }
        }
    }

    fun cargarOpciones(){
        viewModelScope.launch {
            repository.listarPlataformas()
                .onSuccess { lista -> _uiState.update { it.copy(plataformas = lista) } }

            repository.listarGeneros()
                .onSuccess { lista -> _uiState.update { it.copy(generos = lista) } }
        }
    }


    fun abrirFiltro(filtro: String) {
        _uiState.update { it.copy(filtroAbierto = filtro) }
    }

    fun cerrarFiltro() {
        _uiState.update { it.copy(filtroAbierto = null) }
    }

    fun alternarPlataforma(nombre: String) {
        _uiState.update {
            val marcadas = if (nombre in it.plataformasMarcadas) it.plataformasMarcadas - nombre
            else it.plataformasMarcadas + nombre
            it.copy(plataformasMarcadas = marcadas)
        }
    }

    fun alternarGenero(nombre: String) {
        _uiState.update {
            val marcadas = if (nombre in it.generosMarcados) it.generosMarcados - nombre
            else it.generosMarcados + nombre
            it.copy(generosMarcados = marcadas)
        }
    }

    fun cambiarModalidad(modalidad: String?) {
        _uiState.update { it.copy(modalidad = modalidad) }
    }

    fun limpiarFiltros() {
        _uiState.update {
            it.copy(
                plataformasMarcadas = emptySet(),
                generosMarcados = emptySet(),
                modalidad = null,
                precioMax = "",
                filtroAbierto = null
            )
        }
        cargarJuegos()
    }

    fun aplicarFiltros() {
        _uiState.update { it.copy(filtroAbierto = null) }
        cargarJuegos()
    }

    fun cambiarPrecioMax(texto: String) {
        _uiState.update { it.copy(precioMax = texto) }
    }

}