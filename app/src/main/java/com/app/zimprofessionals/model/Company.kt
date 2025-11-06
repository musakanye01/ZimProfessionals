package com.app.zimprofessionals.model

import kotlin.String

data class Company(
    var companyName: String,
    var firstName: String,
    var lastName: String,
    var email: String,
    var password: String,
    var confirmPassword: String,
    var username: String? = null
) {
    constructor(
        username: String, password: String
    ) : this("", "", "", "", password = password, "", username = username)
}