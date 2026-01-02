package com.example.structure.data.repository

import com.example.structure.data.database.remote.AuthApiService
import com.example.structure.data.model.response.MessageResponse
import com.example.structure.domain.repository.AuthRepository
import com.example.structure.utils.NetworkResult
import com.example.structure.utils.handleResponse
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApiService
): AuthRepository {
    override suspend fun requestResetOtp(email: String): NetworkResult<MessageResponse> {
        return handleResponse { authApi.requestResetOtp(email) }
    }
}