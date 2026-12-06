package com.example.myapplication.data.remote

import com.example.myapplication.data.model.CrearEjemplarDTO
import com.example.myapplication.data.model.CrearPedidoDTO
import com.example.myapplication.data.model.CrearVideojuegoDTO
import com.example.myapplication.data.model.LoginDTO
import com.example.myapplication.data.model.LoginRespuestaDTO
import com.example.myapplication.data.model.MostrarVideojuegoDTO
import com.example.myapplication.data.model.PedidoRespuestaDTO
import com.example.myapplication.data.model.PerfilUsuarioDTO
import com.example.myapplication.data.model.RegistrarUsuarioDTO
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @POST("api/login")
    suspend fun login(@Body loginDTO: LoginDTO): Response<LoginRespuestaDTO>

    @POST("api/usuarios/registro")
    suspend fun registrar(@Body registrarUsuarioDTO: RegistrarUsuarioDTO): Response<PerfilUsuarioDTO>

    @GET("api/videojuegos")
    suspend fun listarVideojuegos(

        // Cada @Query añade un filtro a la URL: ?titulo=zel
        // Si vale null, no se añade (= null: si no se pasa, vale null)

        @Query("titulo") titulo: String? = null,
        @Query("plataforma") plataformas: List<String>? = null,
        @Query("genero") generos: List<String>? = null,
        @Query("modalidad") modalidad: String? = null,
        @Query("precioMin") precioMin: Double? = null,
        @Query("precioMax") precioMax: Double? = null

        // Devuelve la respuesta de la API: si ha ido bien, body() trae la lista de juegos;
        // si no, code() dice qué ha fallado (404, 500…)
    ): Response<List<MostrarVideojuegoDTO>>


    @GET("api/videojuegos/plataformas")
    suspend fun listarPlataformas(): Response<List<String>>

    @GET("api/videojuegos/generos")
    suspend fun listarGeneros(): Response<List<String>>

    @GET("api/videojuegos/{id}")
    suspend fun obtenerVideojuego(@Path("id") id: Int): Response<MostrarVideojuegoDTO>

    @POST("api/cliente/pedidos")
    suspend fun crearPedido(@Body crearPedidoDTO: CrearPedidoDTO): Response<PedidoRespuestaDTO>

    @POST("api/tienda/videojuegos")
    suspend fun crearVideojuego(@Body crearVideojuegoDTO: CrearVideojuegoDTO): Response<MostrarVideojuegoDTO>

    @Multipart
    @POST("api/tienda/videojuegos/{id}/imagen")
    suspend fun subirImagen(
        @Path("id") id: Int,
        @Part imagen: MultipartBody.Part
    ): Response<Unit>

    @POST("api/tienda/videojuegos/{id}/ejemplares")
    suspend fun anadirEjemplar(
        @Path("id") id: Int,
        @Body ejemplar: CrearEjemplarDTO
    ): Response<Unit>

    @POST("api/admin/empleados")
    suspend fun crearEmpleado(@Body registrarUsuarioDTO: RegistrarUsuarioDTO): Response<PerfilUsuarioDTO>
    
}