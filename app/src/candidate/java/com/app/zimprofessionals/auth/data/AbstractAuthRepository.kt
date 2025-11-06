package com.app.zimprofessionals.auth.data

import com.app.zimprofessionals.model.User
import com.app.zimprofessionals.model.AuthResponse

interface AbstractAuthRepository {
    suspend fun signUp(user: User): Result<AuthResponse>

    suspend fun login(user: User): Result<AuthResponse>

    suspend fun wakeUpServer()
}