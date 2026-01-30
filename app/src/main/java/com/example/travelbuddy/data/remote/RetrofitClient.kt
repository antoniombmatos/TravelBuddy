package com.example.travelbuddy.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * RetrofitClient
 * Objeto Singleton responsável por criar e configurar a instância do Retrofit.
 * * Bibliotecas usadas:
 * - Retrofit (Square): Para comunicação HTTP/REST.
 * - Gson (Google): Para conversão de JSON para Objetos Kotlin.
 * - OkHttp Logging Interceptor: Para debugging dos pedidos de rede.
 */
object RetrofitClient {

    // URL base da API Python hospedada no PythonAnywhere
    private const val BASE_URL = "https://Telmo.pythonanywhere.com/"

    // Configuração do Logger para visualizar os pedidos no Logcat (Debugging)
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    // Instância preguiçosa (Lazy) do serviço da API
    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Conversor JSON -> Objeto
            .client(client)
            .build()
            .create(ApiService::class.java)
    }
}