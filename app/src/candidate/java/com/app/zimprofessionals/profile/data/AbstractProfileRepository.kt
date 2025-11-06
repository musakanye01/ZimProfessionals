package com.app.zimprofessionals.profile.data

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import com.app.zimprofessionals.model.*
import java.io.File

interface AbstractProfileRepository {
    suspend fun getSkills(): Result<List<Skill>>

    suspend fun getProfessions(): Result<List<Profession>>

    suspend fun getProfile(): Result<Profile>

    suspend fun updateProfile(profile: Profile): Result<Profile>

    suspend fun updateProfilePicture(imageFile: File): Result<ProfilePicture>

    suspend fun deleteAccount(comment: Comment): Result<DeleteAccount>

    suspend fun createScaledBitmap(
        requiredWidth: Int,
        requiredHeight: Int,
        file: File
    ): Bitmap?

    suspend fun createFileFromBitmap(bitmap: Bitmap, context: Context): File

    suspend fun createFileFromUri(context: Context, uri: Uri): File
}