package com.app.zimprofessionals.profile.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File
import javax.inject.Inject

class ProfileDataSource @Inject constructor(private val webService: WebService) :
    AbstractProfileDataSource {

    override suspend fun getSkills(): Result<List<Skill>> {
        return try {
            val request = webService.getSkills()
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun getProfessions(): Result<List<Profession>> {
        return try {
            val request = webService.getProfessions()
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun getProfile(): Result<Profile> {
        return try {
            val request = webService.getProfile()
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun updateProfile(profile: Profile): Result<Profile> {
        return try {
            val request = webService.updateProfile(profile)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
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

    override suspend fun deleteAccount(comment: Comment): Result<DeleteAccount> {
        return try {
            val request = webService.deleteAccount(comment)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }
}