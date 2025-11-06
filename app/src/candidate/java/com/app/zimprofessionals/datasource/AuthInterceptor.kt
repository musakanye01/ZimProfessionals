package com.app.zimprofessionals.datasource

import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class AuthInterceptor(private val token: String?) : Interceptor {

    private lateinit var request: Request

    override fun intercept(chain: Interceptor.Chain): Response {
        request = chain.request()
        val pathSegments = request.url().pathSegments()

        return if (!pathSegments.contains("account")
            && !pathSegments.contains("login")
            && !pathSegments.contains("signup")
            && !pathSegments.contains("pub")
            && !pathSegments.contains("wakeup")
            && token != null
        ) {
            request = request.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()

            chain.proceed(request)
        } else {
            chain.proceed(request)
        }
    }
}