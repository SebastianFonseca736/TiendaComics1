package com.example.tiendacomics.data.network

import com.example.tiendacomics.data.model.Comic
import com.example.tiendacomics.data.models.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // --- LOGIN ---
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<User>

    // --- LISTA DE COMICS ---
    @GET("comics")
    suspend fun getComics(): Response<List<Comic>>
}