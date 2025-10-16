package com.example.tiendacomics.data.api

import com.example.tiendacomics.data.models.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("auth/login")
    suspend fun login(@Body user: User): Response<LoginResponse>
}

data class LoginResponse(
    val token: String,
    val success: Boolean,
    val message: String?
)
