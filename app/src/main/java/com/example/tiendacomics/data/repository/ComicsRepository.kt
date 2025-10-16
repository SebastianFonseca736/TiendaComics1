package com.example.tiendacomics.data.repository

import com.example.tiendacomics.data.api.RetrofitInstance

class ComicsRepository {
    suspend fun getComics() = RetrofitInstance.api.getComics()
}
