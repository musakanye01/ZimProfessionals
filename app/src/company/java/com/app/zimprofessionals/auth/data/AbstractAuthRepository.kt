package com.app.zimprofessionals.auth.data

import com.app.zimprofessionals.model.Company
import com.app.zimprofessionals.model.AuthResponse

interface AbstractAuthRepository {
    suspend fun login(company: Company): Result<AuthResponse>

    suspend fun signUp(company: Company): Result<AuthResponse>
}
