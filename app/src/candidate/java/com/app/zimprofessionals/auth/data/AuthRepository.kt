package com.app.zimprofessionals.auth.data

import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.model.User
import com.app.zimprofessionals.util.wrapEspressoIdlingResource
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val dataSource: AbstractAuthDataSource
) : AbstractAuthRepository {

    override suspend fun signUp(user: User): Result<AuthResponse> = wrapEspressoIdlingResource {
        return@wrapEspressoIdlingResource dataSource.signUp(user)
    }

    override suspend fun login(user: User): Result<AuthResponse> = wrapEspressoIdlingResource {
        return@wrapEspressoIdlingResource dataSource.login(user)
    }

    override suspend fun wakeUpServer() = dataSource.wakeUpServer()
}