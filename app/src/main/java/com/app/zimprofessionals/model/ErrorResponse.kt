package com.app.zimprofessionals.model

data class ErrorResponse(var title: String?, var details: String?, var errors: ValidationError?)

data class ValidationError(
    var Password: List<String>?,
    var LastName: List<String>?,
    var FirstName: List<String>?,
    var Email: List<String>?,
    var ConfirmPassword: List<String>?,
    var Username: List<String>?
)
