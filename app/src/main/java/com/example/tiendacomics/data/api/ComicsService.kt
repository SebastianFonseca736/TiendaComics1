package com.example.tiendacomics.data.api

import com.example.tiendacomics.data.model.Comic
import retrofit2.Response
import retrofit2.http.GET

interface ComicsService {
    @GET("comics") // Ajusta a tu endpoint real
    suspend fun getComics(): Response<List<Comic>>
}
