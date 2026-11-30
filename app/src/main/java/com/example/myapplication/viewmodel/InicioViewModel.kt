package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.repository.VideojuegosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.example.myapplication.data.model.toJuego
import com.example.myapplication.viewmodel.uistate.InicioUIState

class InicioViewModel : ViewModel() {

    private val repository = VideojuegosRepository()
    private val _uiState = MutableStateFlow(InicioUIState())
    val uiState: StateFlow<InicioUIState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null, errorRes = null) }

            repository.listar()
                .onSuccess { lista ->
                    val ordenados = lista.sortedByDescending { it.idVideojuego }
                    _uiState.update {
                        it.copy(
                            cargando = false,
                            destacado = ordenados.firstOrNull()?.toJuego(),
                            recienLlegados = ordenados.drop(1).take(5).map { dto -> dto.toJuego() }
                        )
                    }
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