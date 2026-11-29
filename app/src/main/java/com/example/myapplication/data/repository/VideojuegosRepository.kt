package com.example.myapplication.data.repository

import com.example.myapplication.R
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.model.MostrarVideojuegoDTO
import com.example.myapplication.data.remote.RetrofitClient

class VideojuegosRepository {

    private val api = RetrofitClient.api

    suspend fun listar(
        titulo: String? = null,
        plataformas: List<String>? = null,
        generos: List<String>? = null,
        modalidad: String? = null,
        precioMin: Double? = null,
        precioMax: Double? = null
    ): Result<List<MostrarVideojuegoDTO>> {
        return try {
            val respuesta =
                api.listarVideojuegos(titulo, plataformas, generos, modalidad, precioMin, precioMax)

            if (respuesta.isSuccessful && respuesta.body() != null) {
                Result.success(respuesta.body()!!)
            } else if (respuesta.code() >= 500) {
                Result.failure(MensajeException(R.string.error_servidor))
            } else {
                Result.failure(MensajeException(R.string.error_generico))
            }
        } catch (e: Exception) {
            Result.failure(MensajeException(R.string.error_conexion))
        }
    }

    suspend fun listarPlataformas(): Result<List<String>> {
        return try {
            val respuesta = api.listarPlataformas()

            if (respuesta.isSuccessful && respuesta.body() != null) {
                Result.success(respuesta.body()!!)
            } else if (respuesta.code() >= 500) {
                Result.failure(MensajeException(R.string.error_servidor))
            } else {
                Result.failure(MensajeException(R.string.error_generico))
            }
        } catch (e: Exception) {
            Result.failure(MensajeException(R.string.error_conexion))
        }
    }

    suspend fun listarGeneros(): Result<List<String>> {
        return try {
            val respuesta = api.listarGeneros()

            if (respuesta.isSuccessful && respuesta.body() != null) {
                Result.success(respuesta.body()!!)
            } else if (respuesta.code() >= 500) {
                Result.failure(MensajeException(R.string.error_servidor))
            } else {
                Result.failure(MensajeException(R.string.error_generico))
            }
        } catch (e: Exception) {
            Result.failure(MensajeException(R.string.error_conexion))
        }
    }

    suspend fun obtener(id : Int): Result<MostrarVideojuegoDTO> {
        return try {
            val respuesta = api.obtenerVideojuego(id)

            if (respuesta.isSuccessful && respuesta.body() != null) {
                Result.success(respuesta.body()!!)
            } else if (respuesta.code() >= 500) {
                Result.failure(MensajeException(R.string.error_servidor))
            } else {
                Result.failure(MensajeException(R.string.error_generico))
            }
        } catch (e: Exception) {
            Result.failure(MensajeException(R.string.error_conexion))
        }
    }
}