package com.example.myapplication.data.remote

import com.example.myapplication.data.Sesion
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    const val BASE_URL = "http://localhost:8080/"

    // Si hay sesión, añade "Authorization: Bearer <token>" a todas las peticiones
    private val cliente = OkHttpClient.Builder()
        .addInterceptor { cadena ->
            val peticion = cadena.request()
            val token = Sesion.token
            val peticionFinal = if (token != null) {
                peticion.newBuilder()
                    .header("Authorization", "Bearer $token")
                    .build()
            } else {
                peticion
            }
            cadena.proceed(peticionFinal)
        }
        .build()

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(cliente)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}