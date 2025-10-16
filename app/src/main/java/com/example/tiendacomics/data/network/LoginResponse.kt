package com.example.tiendacomics.data.network
import com.example.tiendacomics.data.models.User

data class LoginResponse(
    val authToken: String?, // ajusta según respuesta real de Xano
    val success: Boolean = false
)