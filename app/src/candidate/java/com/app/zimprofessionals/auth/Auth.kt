package com.app.zimprofessionals.auth

import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.model.AuthResponse
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
class Auth(context: Context) {

    private val authenticatedUser = AuthenticatedUser
    private val userPreferences: SharedPreferences

    init {
        userPreferences = context.getSharedPreferences(USER_INFO_PREFS, Context.MODE_PRIVATE)
        authenticatedUser.token = userPreferences.getString(TOKEN, null)
        authenticatedUser.expiration = userPreferences.getString(EXPIRATION, null)

        if (!isLoggedIn()) logout()
    }

    fun login(authResponse: AuthResponse) {
        if (!isLoggedIn()) {
            authenticatedUser.token = authResponse.token
            authenticatedUser.expiration = authResponse.expiration

            userPreferences.edit().run {
                putString(TOKEN, authenticatedUser.token)
                putString(EXPIRATION, authenticatedUser.expiration)
            }.apply()
        }
    }

    fun isLoggedIn(): Boolean {
        return authenticatedUser.token != null && !tokenHasExpired()
    }

    fun logout() {
        authenticatedUser.token = null
        authenticatedUser.expiration = null

        userPreferences.edit().run {
            putString(TOKEN, null)
            putString(EXPIRATION, null)
        }.apply()
    }

    private fun tokenHasExpired(): Boolean {
        val dateTimeFormatter = DateTimeFormatter.ISO_INSTANT
        val zonedDateTimeFormatter = dateTimeFormatter.withZone(ZoneId.systemDefault())
        val expirationZonedDateTime =
            ZonedDateTime.parse(authenticatedUser.expiration, zonedDateTimeFormatter)
        val currentZonedDateTime = ZonedDateTime.now()

        return currentZonedDateTime.isAfter(expirationZonedDateTime)
    }
}

const val USER_RESPONSE = "USER_RESPONSE"
const val TOKEN = "TOKEN"
const val EXPIRATION = "EXPIRATION"
const val USER_INFO_PREFS = "UserInfo"