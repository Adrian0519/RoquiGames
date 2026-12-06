package com.example.myapplication.data.repository

import com.example.myapplication.R
import com.example.myapplication.data.MensajeException
import com.example.myapplication.data.model.CrearEjemplarDTO
import com.example.myapplication.data.model.CrearPedidoDTO
import com.example.myapplication.data.model.CrearVideojuegoDTO
import com.example.myapplication.data.model.ErrorDTO
import com.example.myapplication.data.model.Juego
import com.example.myapplication.data.model.LineaPedidoDTO
import com.example.myapplication.data.model.MostrarVideojuegoDTO
import com.example.myapplication.data.model.PedidoRespuestaDTO
import com.example.myapplication.data.remote.RetrofitClient
import com.google.gson.Gson
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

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

    suspend fun obtener(id: Int): Result<MostrarVideojuegoDTO> {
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

    suspend fun crear(juego: CrearVideojuegoDTO): Result<MostrarVideojuegoDTO> {
        return try {
            val respuesta = api.crearVideojuego(juego)

            if (respuesta.isSuccessful && respuesta.body() != null) {
                Result.success(respuesta.body()!!)
            } else if (respuesta.code() == 401 || respuesta.code() == 403) {
                // Sin token, token caducado o el usuario no es personal de la tienda
                Result.failure(MensajeException(R.string.gestion_error_permiso))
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

    private fun leerError(cuerpo: String?): String? {
        if (cuerpo.isNullOrBlank()) return null
        return try {
            Gson().fromJson(cuerpo, ErrorDTO::class.java)?.error
        } catch (e: Exception) {
            null
        }
    }

    suspend fun subirImagen(id: Int, bytes: ByteArray, tipo: String): Result<Unit> {
        return try {
            val cuerpo = bytes.toRequestBody(tipo.toMediaType())
            val parte = MultipartBody.Part.createFormData("imagen", "portada.jpg", cuerpo)
            val respuesta = api.subirImagen(id, parte)

            if (respuesta.isSuccessful) {
                Result.success(Unit)
            } else if (respuesta.code() == 401 || respuesta.code() == 403) {
                Result.failure(MensajeException(R.string.gestion_error_permiso))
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

    suspend fun anadirEjemplar(id: Int, ejemplar: CrearEjemplarDTO): Result<Unit>{
        return try {

        val respuesta = api.anadirEjemplar(id, ejemplar)

            if (respuesta.isSuccessful) {
                Result.success(Unit)
            } else if (respuesta.code() == 401 || respuesta.code() == 403) {
                Result.failure(MensajeException(R.string.gestion_error_permiso))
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
}