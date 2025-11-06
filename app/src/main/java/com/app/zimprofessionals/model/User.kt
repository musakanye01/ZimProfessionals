package com.app.zimprofessionals.model


data class User(
    var firstName: String,
    var lastName: String,
    var email: String,
    var password: String,
    var confirmPassword: String,
    var username: String? = ""
) {
    constructor() : this("", "", "", "", "", "")

    constructor(
        username: String, password: String
    ) : this("", "", "", password = password, "", username = username)
}

data class Profile(
    var firstName: String? = null,
    var lastName: String? = null,
    var email: String? = null,
    var profileImage: ProfilePicture? = null,
    var skill1Id: String? = null,
    var skill1Name: String? = null,
    var skill2Id: String? = null,
    var skill2Name: String? = null,
    var skill3Id: String? = null,
    var skill3Name: String? = null,
    var aboutMe: String? = null,
    var professionExperienceLevel: Int = -1,
    var aboutMeBrief: String? = null,
    var professionId: String? = null,
    var professionName: String? = null,
    var currency: String? = null,
    var hourlyRate: Int = NO_RATE
)

data class ProfilePicture(
    var id: String? = null,
    var isImage: Boolean = false,
    var name: String? = null,
    var url: String? = null
)

const val NO_RATE = -1





