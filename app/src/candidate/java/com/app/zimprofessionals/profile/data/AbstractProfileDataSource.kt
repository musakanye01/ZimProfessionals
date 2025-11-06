package com.app.zimprofessionals.profile.data

import com.app.zimprofessionals.model.*
import java.io.File

interface AbstractProfileDataSource {
    suspend fun getSkills(): Result<List<Skill>>

    suspend fun getProfessions(): Result<List<Profession>>

    suspend fun getProfile(): Result<Profile>

    suspend fun updateProfile(profile: Profile): Result<Profile>

    suspend fun updateProfilePicture(imageFile: File): Result<ProfilePicture>

    suspend fun deleteAccount(comment: Comment):Result<DeleteAccount>
}