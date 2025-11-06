package com.app.zimprofessionals.auth.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.model.User
import javax.inject.Inject

class TestAuthDataSource @Inject constructor(private val webService: WebService) :
    AbstractAuthDataSource {

    override suspend fun signUp(user: User): Result<AuthResponse> {
        val response = webService.signUp(user)
        return Result.success(response)
    }

    override suspend fun login(user: User): Result<AuthResponse> {
        val response = webService.login(user)
        return Result.success(response)
    }

    override suspend fun wakeUpServer() {
        //No-op
    }
}