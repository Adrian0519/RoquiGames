package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.util.copy
import com.example.myapplication.data.Carrito
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.Sesion
import com.example.myapplication.data.repository.PedidosRepository
import com.example.myapplication.data.repository.VideojuegosRepository
import com.example.myapplication.viewmodel.uistate.CarritoUIState
import com.example.myapplication.viewmodel.uistate.DetalleUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CarritoViewModel : ViewModel() {

    private val repository = PedidosRepository()
    private val _uiState = MutableStateFlow(CarritoUIState())
    val uiState: StateFlow<CarritoUIState> = _uiState.asStateFlow()

    fun quitar(idLinea: Int) = Carrito.quitar(idLinea)

    fun cambiarDias(idLinea: Int, dias: Int) = Carrito.cambiarDias(idLinea, dias)

    fun confirmar() {
        if (Carrito.lineas.isEmpty()) return

        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null, errorRes = null) }

            repository.crearPedido(Carrito.lineasParaPedido())
                .onSuccess { pedido ->
                    Carrito.vaciar()
                    _uiState.update { it.copy(cargando = false, pedidoHecho = pedido) }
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

    // Tras ver el resumen, volver a un carrito vacío normal
    fun cerrarResumen() {
        _uiState.update { it.copy(pedidoHecho = null) }
    }
}

