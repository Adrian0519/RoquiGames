package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Carrito
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.Sesion
import com.example.myapplication.data.model.toJuego
import com.example.myapplication.data.repository.VideojuegosRepository
import com.example.myapplication.viewmodel.uistate.CatalogoUIState
import com.example.myapplication.viewmodel.uistate.DetalleUIState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetalleViewModel : ViewModel() {

    private val repository = VideojuegosRepository()
    private val _uiState = MutableStateFlow(DetalleUIState())
    val uiState: StateFlow<DetalleUIState> = _uiState.asStateFlow()


    fun cargar(id: Int) {
            viewModelScope.launch {
                _uiState.update { it.copy(cargando = true, error = null, errorRes = null) }

                repository.obtener(id)
                    .onSuccess { juego ->
                        _uiState.update { it.copy(cargando = false, juego = juego) }
                    }.onFailure { e ->
                        if (e is MensajeException) {
                            _uiState.update { it.copy(cargando = false, errorRes = e.mensaje) }
                        } else {
                            _uiState.update { it.copy(cargando = false, error = e.message) }
                        }
                    }
            }
        }


    fun anadirAlCarrito(tipo: String): Boolean {
        if (Sesion.usuario == null) return false
        val juego = _uiState.value.juego ?: return false
        Carrito.anadir(juego, tipo)
        return true
    }

    }
