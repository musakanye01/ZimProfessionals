package com.app.zimprofessionals.jobs.data

import com.app.zimprofessionals.model.*

interface AbstractJobRepository {
    suspend fun getJobs(filterType: JobFilterType): Result<JobResponse>

    suspend fun getJobDetails(jobId: String): Result<Job>

    suspend fun likeJob(jobId: Like): Result<Unit>

    suspend fun unlikeJob(jobId: Unlike): Result<Unit>

    suspend fun getAppliedJobs(): Result<JobResponse>
}