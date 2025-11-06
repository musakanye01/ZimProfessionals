package com.app.zimprofessionals.auth.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.model.User
import javax.inject.Inject

class AuthDataSource @Inject constructor(private val webService: WebService) :
    AbstractAuthDataSource {

    override suspend fun signUp(user: User): Result<AuthResponse> {
        return try {
            val request = webService.signUp(user)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun login(user: User): Result<AuthResponse> {
        return try {
            val request = webService.login(user)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun wakeUpServer() {
        try {
            webService.wakeUpServer()
        } catch (error: Throwable) {
            error.onFailure()
        }
    }
}