package com.app.zimprofessionals.jobs.data

import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.JobResponse
import com.app.zimprofessionals.model.Like
import com.app.zimprofessionals.model.Unlike

interface AbstractJobDataSource {
    suspend fun getJobs(): Result<JobResponse>

    suspend fun getJobDetails(jobId: String): Result<Job>

    suspend fun likeJob(jobId: Like): Result<Unit>

    suspend fun unlikeJob(jobId: Unlike): Result<Unit>
}