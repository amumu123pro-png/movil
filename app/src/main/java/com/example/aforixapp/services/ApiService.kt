package com.example.aforixapp.services

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// 1️⃣ Define la interfaz con los endpoints de tu API
interface AforoApi {
    @GET("locales")  // <-- Ajusta según tu endpoint real
    fun getLocales(): Call<List<Local>>
}

// 2️⃣ Implementa el servicio que usa Retrofit
object ApiService {

    private const val BASE_URL = "https://tu-servidor-api.com/api/" // <-- cámbialo por el real

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(AforoApi::class.java)

    fun getLocales(
        onSuccess: (List<Local>) -> Unit,
        onError: (String) -> Unit
    ) {
        api.getLocales().enqueue(object : Callback<List<Local>> {
            override fun onResponse(
                call: Call<List<Local>>,
                response: Response<List<Local>>
            ) {
                if (response.isSuccessful) {
                    response.body()?.let { onSuccess(it) }
                        ?: onError("Sin datos recibidos")
                } else {
                    onError("Error ${response.code()}: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<Local>>, t: Throwable) {
                onError("Error de red: ${t.message}")
            }
        })
    }
}
