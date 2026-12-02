package com.example.myapplication.data.repository

import com.example.myapplication.R
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.model.CrearPedidoDTO
import com.example.myapplication.data.model.ErrorDTO
import com.example.myapplication.data.model.LineaPedidoDTO
import com.example.myapplication.data.model.PedidoRespuestaDTO
import com.example.myapplication.data.remote.RetrofitClient
import com.google.gson.Gson

class PedidosRepository {
    private val api = RetrofitClient.api

    suspend fun crearPedido(lineas: List<LineaPedidoDTO>): Result<PedidoRespuestaDTO> {
        return try {
            val respuesta = api.crearPedido(CrearPedidoDTO(lineas))

            if (respuesta.isSuccessful && respuesta.body() != null) {
                Result.success(respuesta.body()!!)
            } else if (respuesta.code() == 401 || respuesta.code() == 403) {
                // Sin token, token caducado o el usuario no es cliente
                Result.failure(MensajeException(R.string.pedido_error_sesion))
            } else if (respuesta.code() >= 500) {
                Result.failure(MensajeException(R.string.error_servidor))
            } else {
                val mensajeApi = leerError(respuesta.errorBody()?.string())
                if (mensajeApi != null) {
                    Result.failure(Exception(mensajeApi))
                } else {
                    Result.failure(MensajeException(R.string.error_generico))
                }
            }
        } catch (e: Exception) {
            Result.failure(MensajeException(R.string.error_conexion))
        }
    }

    // Saca el mensaje de un error de la API: {"error": "..."}. Si no hay, devuelve null
    private fun leerError(json: String?): String? {
        return try {
            Gson().fromJson(json, ErrorDTO::class.java)?.error
        } catch (e: Exception) {
            null
        }
    }
}