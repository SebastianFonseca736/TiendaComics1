package com.example.tiendacomics.util

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("tienda_comics_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_TOKEN = "auth_token"
        private const val KEY_LOGGED_IN = "is_logged_in"
    }

    fun saveSession(token: String) {
        prefs.edit().apply {
            putString(KEY_TOKEN, token)
            putBoolean(KEY_LOGGED_IN, true)
            apply()
        }
    }

    fun getToken(): String? = prefs.getString(KEY_TOKEN, null)
    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED_IN, false)

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}
