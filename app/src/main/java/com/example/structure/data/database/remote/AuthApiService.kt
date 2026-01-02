package com.example.structure.data.database.remote

import com.example.structure.data.model.response.MessageResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {
    @POST("api/v1/auth/request-password-otp")
    suspend fun requestResetOtp(@Body email: String): Response<MessageResponse?>
}