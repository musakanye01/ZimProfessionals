package com.app.zimprofessionals.auth

import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.model.AuthResponse
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
class Auth @Inject constructor(context: Context) {

    private val user = AuthenticatedUser
    private val companyPreferences: SharedPreferences

    init {
        companyPreferences = context.getSharedPreferences(COMPANY_INFO_PREFS, Context.MODE_PRIVATE)
        user.token = companyPreferences.getString(TOKEN, null)
        user.expiration = companyPreferences.getString(EXPIRATION, null)

        if (!isLoggedIn()) logout()
    }

    fun login(authResponse: AuthResponse) {
        if (!isLoggedIn()) {
            user.token = authResponse.token
            user.expiration = authResponse.expiration

            companyPreferences.edit().run {
                putString(TOKEN, user.token)
                putString(EXPIRATION, user.expiration)
            }.apply()
        }
    }

    fun isLoggedIn(): Boolean {
        return user.token != null && !tokenHasExpired()
    }

    private fun logout() {
        user.token = null
        user.expiration = null

        companyPreferences.edit().run {
            putString(TOKEN, null)
            putString(EXPIRATION, null)
        }.apply()
    }

    private fun tokenHasExpired(): Boolean {
        val dateTimeFormatter = DateTimeFormatter.ISO_INSTANT
        val zonedDateTimeFormatter = dateTimeFormatter.withZone(ZoneId.systemDefault())
        val expirationZonedDateTime =
            ZonedDateTime.parse(user.expiration, zonedDateTimeFormatter)
        val currentZonedDateTime = ZonedDateTime.now()

        return currentZonedDateTime.isAfter(expirationZonedDateTime)
    }
}

const val AUTH_RESPONSE = "AUTH_RESPONSE"
const val TOKEN = "TOKEN"
const val EXPIRATION = "EXPIRATION"
const val COMPANY_INFO_PREFS = "CompanyInfo"