package com.app.zimprofessionals.ext

import android.util.Log
import com.app.zimprofessionals.model.ErrorResponse
import com.google.gson.Gson
import retrofit2.HttpException
import java.io.IOException


fun Throwable.onFailure(): Exception {
    printStackTrace()

    var errorMessage = ""

    return when (this) {
        is HttpException -> {
            errorMessage = when (code()) {
                BAD_REQUEST -> {
                    val errorText = response()?.errorBody()?.charStream()
                    var text = ""
                    try {
                        val errorBody: ErrorResponse =
                            Gson().fromJson(errorText, ErrorResponse::class.java)


                        if (errorBody.title != null) {
                            text += errorBody.title
                        }
                        if (errorBody.details != null) {
                            text += errorBody.details
                        }
                        if (errorBody.errors != null) {
                            val firstNameError = errorBody.errors?.FirstName
                            val lastNameError = errorBody.errors?.LastName
                            val emailError = errorBody.errors?.Email
                            val passwordError = errorBody.errors?.Password
                            val confirmPasswordError = errorBody.errors?.ConfirmPassword
                            val usernameError = errorBody.errors?.Username

                            firstNameError?.forEach {
                                text += it
                            }
                            lastNameError?.forEach {
                                text += it
                            }
                            emailError?.forEach {
                                text += it
                            }
                            passwordError?.forEach {
                                text += it
                            }
                            confirmPasswordError?.forEach {
                                text += it
                            }
                            usernameError?.forEach {
                                text += it
                            }

                            Log.e("Errors", text)

                            text
                        } else {
                            Log.e("Errors", text)
                            text
                        }

                    } catch (exception: Exception) {
                        Log.e("Errors", "Oops failed to process Json")
                        exception.printStackTrace()
                        "An unexpected error occurred"
                    }
                }
                UNAUTHORIZED -> {
                    "You are unauthorized to access the requested resources."
                }
                INTERNAL_SERVER_ERROR -> {
                    "An error occurred on our server. Please try again later"
                }
                else -> {
                    "Oops an unexpected error occurred"
                }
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

private fun getErrorMessage(errorText: String): String {
    val colonIndex: Int = errorText.indexOf(":") + 2
    val title = errorText.substring(colonIndex)

    val quotationFirstIndex = title.indexOf("\"")
    return title.substring(0, quotationFirstIndex)
}

private const val BAD_REQUEST = 400
private const val UNAUTHORIZED = 401
private const val INTERNAL_SERVER_ERROR = 500
