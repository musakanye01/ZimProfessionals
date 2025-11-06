package com.app.zimprofessionals.auth.data

import android.util.Log
import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.Company
import com.app.zimprofessionals.model.AuthResponse
import javax.inject.Inject

class AuthRemoteDataSource @Inject constructor(private val webService: WebService) :
    AbstractAuthDataSource {

    override suspend fun signUp(company: Company): Result<AuthResponse> {
        return try {
            val request = webService.signUp(company)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun login(company: Company): Result<AuthResponse> {
        return try {
            val request = webService.login(company)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }
}