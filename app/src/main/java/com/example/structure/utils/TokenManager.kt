package com.example.structure.utils

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject

class TokenManager @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    fun saveToken(token: String) = prefs.edit { putString("user_token", token) }

    fun getToken(): String? = prefs.getString("user_token", null)

    fun clearToken() = prefs.edit { remove("user_token") }
}