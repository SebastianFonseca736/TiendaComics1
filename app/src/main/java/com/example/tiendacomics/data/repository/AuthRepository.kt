package com.example.tiendacomics.data.repository

import com.example.tiendacomics.data.api.RetrofitInstance
import com.example.tiendacomics.data.network.LoginRequest

class AuthRepository {
    suspend fun login(request: LoginRequest) = RetrofitInstance.api.login(request)
}