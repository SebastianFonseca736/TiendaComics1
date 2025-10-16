package com.example.tiendacomics.data.api

data class ApiResponse(
    val success: Boolean,
    val message: String,
    val token: String?
)