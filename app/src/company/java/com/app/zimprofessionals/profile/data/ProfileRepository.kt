package com.app.zimprofessionals.profile.data

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.app.zimprofessionals.model.CompanyProfile
import com.app.zimprofessionals.model.ProfilePicture
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import javax.inject.Inject

class ProfileRepository @Inject constructor(private val dataSource: AbstractProfileDataSource) :
    AbstractProfileRepository {

    override suspend fun getProfile(): Result<CompanyProfile> = dataSource.getProfile()

    override suspend fun updateProfile(profile: CompanyProfile): Result<CompanyProfile> =
        dataSource.updateProfile(profile)

    override suspend fun updateProfilePicture(imageFile: File): Result<ProfilePicture> =
        dataSource.updateProfilePicture(imageFile)

    override suspend fun createFileFromUri(context: Context, uri: Uri) =
        dataSource.createFileFromUri(context, uri)
}