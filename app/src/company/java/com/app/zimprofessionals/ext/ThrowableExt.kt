package com.app.zimprofessionals.ext

import retrofit2.HttpException
import java.io.IOException


fun Throwable.onFailure(): Exception {
    printStackTrace()

    val errorMessage: String

    return when (this) {
        is HttpException -> {
            errorMessage = when (code()) {
                BAD_REQUEST -> "Your details are incorrect. Please recheck your details"
                UNAUTHORIZED -> "You are unauthorized to access the requested resources."
                INTERNAL_SERVER_ERROR -> "An error occurred on our server. Please try again later"
                else -> "Oops an unexpected error occurred"
            }

            val exception = when (code()) {
                BAD_REQUEST -> Exception(errorMessage)
                UNAUTHORIZED -> Exception(errorMessage)
                INTERNAL_SERVER_ERROR -> Exception(errorMessage)
                else -> Exception(errorMessage, this)
            }
            exception
        }
        is IOException -> {
            errorMessage = "Please check your internet Connection and Try again"
            Exception(errorMessage, this)
        }
        else -> {
            errorMessage = "Oops an unexpectedError occurred. Please try again"
            Exception(errorMessage, this)
        }
    }
}

private const val BAD_REQUEST = 400
private const val UNAUTHORIZED = 401
private const val INTERNAL_SERVER_ERROR = 500
