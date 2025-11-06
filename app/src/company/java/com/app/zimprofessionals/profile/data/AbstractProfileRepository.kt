package com.app.zimprofessionals.profile.data

import android.content.Context
import android.net.Uri
import com.app.zimprofessionals.model.CompanyProfile
import com.app.zimprofessionals.model.ProfilePicture
import java.io.File

interface AbstractProfileRepository {

    suspend fun getProfile(): Result<CompanyProfile>

    suspend fun updateProfile(profile: CompanyProfile): Result<CompanyProfile>

    suspend fun createFileFromUri(context: Context, uri: Uri): File

    suspend fun updateProfilePicture(imageFile: File): Result<ProfilePicture>
}