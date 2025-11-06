package com.app.zimprofessionals.ext

import com.app.zimprofessionals.R
import com.google.android.material.textfield.TextInputLayout


fun TextInputLayout.checkIfEmpty(): Boolean {
    val text = "${editText?.text}"
    return if (text.isNotEmpty()) {
        true
    } else {
        error = context.getString(R.string.error_empty_field)
        false
    }
}

fun TextInputLayout.isEmailValid(): Boolean {
    val emailPattern = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}\$"
    val regex = Regex(emailPattern, options = setOf(RegexOption.IGNORE_CASE))
    val text = "${editText?.text}"

    return if (regex.matches(text)) {
        true
    } else {
        error = context.getString(R.string.error_invalid_email)
        false
    }
}

fun TextInputLayout.isPasswordValid(): Boolean {
    val passwordPattern = "(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[-+_!@#\$%^&*.,?])^[^ ]+\$"
    val regex = Regex(passwordPattern, options = setOf(RegexOption.IGNORE_CASE))
    val text = "${editText?.text}"

    return if (regex.matches(text)) {
        true
    } else {
        error = context.getString(R.string.error_password_syntax)
        false
    }
}

fun TextInputLayout.doPasswordsMatch(textInputLayout: TextInputLayout): Boolean {
    val textOne = "${editText?.text}"
    val textTwo = "${textInputLayout.editText?.text}"

    return if (textOne == textTwo) {
        true
    } else {
        error = context.getString(R.string.error_passwords_should_match)
        false
    }
}
