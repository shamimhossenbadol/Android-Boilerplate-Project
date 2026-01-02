package com.example.structure.domain.repository

import com.example.structure.data.model.response.MessageResponse
import com.example.structure.utils.NetworkResult

interface AuthRepository {
    suspend fun requestResetOtp(email: String): NetworkResult<MessageResponse>
}