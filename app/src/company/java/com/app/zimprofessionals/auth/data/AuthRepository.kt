package com.app.zimprofessionals.auth.data

import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.model.Company
import javax.inject.Inject

class AuthRepository @Inject constructor(private val dataSource: AbstractAuthDataSource) :
    AbstractAuthRepository {

    override suspend fun signUp(company: Company): Result<AuthResponse> =
        dataSource.signUp(company)

    override suspend fun login(company: Company): Result<AuthResponse> =
        dataSource.login(company)

}