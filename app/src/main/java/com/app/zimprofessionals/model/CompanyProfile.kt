package com.app.zimprofessionals.model

data class CompanyProfile(
    var industry: String? = null,
    var address: String? = null,
    var name: String? = null,
    var telephone: String? = null,
    var city: String? = null,
    var country: String? = null,
    var email: String? = null,
    var about: String? = null,
    var logo: ProfilePicture? = null
)
