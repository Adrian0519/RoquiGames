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

            repository.listar(titulo = titulo)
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
}