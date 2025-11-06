package com.app.zimprofessionals.datasource

import com.app.zimprofessionals.model.*
import okhttp3.RequestBody
import retrofit2.http.*

interface WebService {
    @POST("api/account/signup")
    suspend fun signUp(@Body user: User): AuthResponse

    @POST("api/account/login")
    suspend fun login(@Body user: User): AuthResponse

    @GET("api/cand/jobs/getall")
    suspend fun getJobs(): JobResponse

    @GET("api/cand/jobs/get")
    suspend fun getJobDetails(@Query("id") jobId: String): Job

    @POST("api/cand/jobs/like")
    suspend fun likeJob(@Body jobId: Like)

    @POST("api/cand/jobs/unlike")
    suspend fun unlike(@Body jobId: Unlike)

    @GET("api/cand/myprofile/get")
    suspend fun getProfile(): Profile

    @PUT("api/cand/myprofile/update")
    suspend fun updateProfile(@Body profile: Profile): Profile

    @POST("api/cand/applications/apply")
    suspend fun apply(@Body apply: Apply): ApplyResponse

    @GET("api/shd/skills/getall")
    suspend fun getSkills(): List<Skill>

    @POST("api/sh/upload")
    suspend fun updateProfilePicture(@Body file: RequestBody): ProfilePicture

    @GET("api/pub/professions/getall")
    suspend fun getProfessions(): List<Profession>

    @GET("api/wakeup")
    suspend fun wakeUpServer()

    @POST("api/cand/myprofile/deletemepermanently")
    suspend fun deleteAccount(@Body comments: Comment): DeleteAccount

}

const val BASE_URL = "https://zimprofessionals.com/"