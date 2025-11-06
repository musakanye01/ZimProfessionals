package com.app.zimprofessionals.datasource

import com.app.zimprofessionals.model.*
import okhttp3.RequestBody
import retrofit2.http.*

interface WebService {

    @POST("api/account/register")
    suspend fun signUp(@Body company: Company): AuthResponse

    @POST("api/account/login")
    suspend fun login(@Body company: Company): AuthResponse

    @GET("api/org/jobs/getall?p=1&s=20&q=")
    suspend fun getJobs(): JobResponse

    @POST("api/org/jobs/create")
    suspend fun postJob(@Body job: AddJob): Job

    @GET("api/org/jobs/get")
    suspend fun getJob(@Query("id") jobId: String): Job

    @PUT("api/org/jobs/delete")
    suspend fun deleteJob(@Body job: DeleteJob)

    @PUT("api/org/jobs/update")
    suspend fun updateJobDetails(@Body job: UpdateJob): Job

    @GET("api/org/applications/job")
    suspend fun viewApplicants(@Query("jobId") jobId: String): ApplicantResponse

    @GET("api/org/profile/get")
    suspend fun getProfile(): CompanyProfile

    @GET("api/shd/skills/getall")
    suspend fun getSkills(): List<Skill>

    @POST("api/sh/upload")
    suspend fun updateProfilePicture(@Body file: RequestBody): ProfilePicture

    @PUT("api/org/profile/update")
    suspend fun updateProfile(@Body profile: CompanyProfile): CompanyProfile
}

const val BASE_URL = "https://zimprofessionals.com/"
