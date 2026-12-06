package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.R
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.model.CrearEjemplarDTO
import com.example.myapplication.data.repository.VideojuegosRepository
import com.example.myapplication.viewmodel.uistate.AnadirEjemplarUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AnadirEjemplarViewModel : ViewModel() {

    private val repository = VideojuegosRepository()
    private val _uiState = MutableStateFlow(AnadirEjemplarUIState())
    val uiState: StateFlow<AnadirEjemplarUIState> = _uiState.asStateFlow()

    fun cambiarCodigo(texto: String) = _uiState.update { it.copy(codigo = texto) }
    fun cambiarObservaciones(texto: String) = _uiState.update { it.copy(observaciones = texto) }

    fun anadir(id: Int) {
        val estado = _uiState.value

        if (estado.codigo.isBlank()) {
            _uiState.update { it.copy(errorRes = R.string.ejemplar_error_vacio, error = null) }
            return
        }

        val ejemplar = CrearEjemplarDTO(
            codigoEjemplar = estado.codigo.trim(),
            observaciones = estado.observaciones.ifBlank { null }
        )

        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null, errorRes = null) }
            repository.anadirEjemplar(id, ejemplar)
                .onSuccess { _uiState.update { it.copy(cargando = false, creado = true) } }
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