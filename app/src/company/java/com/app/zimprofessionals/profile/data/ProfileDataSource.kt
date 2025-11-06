package com.app.zimprofessionals.profile.data

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.CompanyProfile
import com.app.zimprofessionals.model.ProfilePicture
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import javax.inject.Inject

class ProfileDataSource @Inject constructor(private val webService: WebService) :
    AbstractProfileDataSource {

    override suspend fun getProfile(): Result<CompanyProfile> {
        return try {
            val request = webService.getProfile()
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun updateProfile(profile: CompanyProfile): Result<CompanyProfile> {
        return try {
            val request = webService.updateProfile(profile)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun createFileFromUri(context: Context, uri: Uri): File {
            val destinationFilename =
                File(context.filesDir.path + File.separatorChar + queryName(context, uri));
            try {
                context.contentResolver.openInputStream(uri).use {
                    it?.let { createFileFromStream(it, destinationFilename) };
                }
            } catch (exception: Exception) {
                exception.printStackTrace()
            }
            return destinationFilename
        }

    override suspend fun updateProfilePicture(imageFile: File): Result<ProfilePicture> {
        return try {
            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file",
                    imageFile.name,
                    RequestBody.create(MultipartBody.FORM, imageFile)
                ).build()

            val request = webService.updateProfilePicture(requestBody)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    private fun createFileFromStream(inputStream: InputStream, destinationFilename: File) {
        try {
            FileOutputStream(destinationFilename).use { outputStream ->
                val buffer = ByteArray(4096)
                var length: Int
                while (inputStream.read(buffer).also { length = it } > 0) {
                    outputStream.write(buffer, 0, length)
                }
                outputStream.flush()
            }
        } catch (exception: Exception) {
            exception.printStackTrace()
        }
    }

    private fun queryName(context: Context, uri: Uri): String {
        context.contentResolver.query(
            uri,
            null,
            null,
            null,
            null
        )!!.use { cursor ->
            val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            cursor.moveToFirst()
            return cursor.getString(nameIndex)
        }
    }
}

// TODO: Move the logic to another dataSource since this is just processing data locally 