package com.app.zimprofessionals.auth

import com.app.zimprofessionals.auth.data.AbstractAuthRepository
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.model.User

class FakeAuthRepository : AbstractAuthRepository {

    var shouldReturnError = false

    override suspend fun signUp(user: User): Result<AuthResponse> {
        return getAuthResponse()
    }

    override suspend fun login(user: User): Result<AuthResponse> {
        return getAuthResponse()
    }

    override suspend fun wakeUpServer() {
        // No-imp
    }

    private fun getAuthResponse(): Result<AuthResponse> {
        return if (shouldReturnError) {
            Result.failure(Exception(EXCEPTION))
        } else {
            val authResponse = AuthResponse(TOKEN, EXPIRATION)
            Result.success(authResponse)
        }
    }
}

const val EXCEPTION = "Exception"
const val TOKEN = "Token"
const val EXPIRATION = "Expiration"