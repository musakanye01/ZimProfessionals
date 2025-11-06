package com.app.zimprofessionals.profile.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.model.*
import java.io.File
import javax.inject.Inject

class TestProfileDataSource @Inject constructor(private val webService: WebService) :
    AbstractProfileDataSource {


    override suspend fun getSkills(): Result<List<Skill>> {
        val response = webService.getSkills()
        return Result.success(response)
    }

    override suspend fun getProfessions(): Result<List<Profession>> {
        val response = webService.getProfessions()
        return Result.success(response)
    }

    override suspend fun getProfile(): Result<Profile> {
        val response = webService.getProfile()
        return Result.success(response)
    }

    override suspend fun updateProfile(profile: Profile): Result<Profile> {
        val response = webService.updateProfile(profile)
        return Result.success(response)
    }

    override suspend fun updateProfilePicture(imageFile: File): Result<ProfilePicture> {
        TODO("Not yet implemented")
    }

    override suspend fun deleteAccount(comment: Comment): Result<DeleteAccount> {
        val response = webService.deleteAccount(comment)
        return Result.success(response)
    }
}
// TODO: Also test for errors