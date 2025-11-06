package com.app.zimprofessionals.jobs.data

import com.app.zimprofessionals.model.*

interface AbstractJobRepository {
    // Get All the Jobs listed/posted by this company ( the company that is currently logged in the application )
    suspend fun getJobs(): Result<JobResponse>

    suspend fun postJob(job: AddJob): Result<Job>

    suspend fun getJob(jobId: String): Result<Job>

    suspend fun deleteJob(job: DeleteJob)

    suspend fun updateJobDetails(job: UpdateJob): Result<Job>

    suspend fun getSkills(): Result<List<Skill>>
}