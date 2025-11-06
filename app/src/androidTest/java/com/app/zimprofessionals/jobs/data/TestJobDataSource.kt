package com.app.zimprofessionals.jobs.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.JobResponse
import com.app.zimprofessionals.model.Like
import com.app.zimprofessionals.model.Unlike
import javax.inject.Inject

class TestJobDataSource @Inject constructor(private val webService: WebService) :
    AbstractJobDataSource {
    override suspend fun getJobs(): Result<JobResponse> {
        val response = webService.getJobs()
        return Result.success(response)
    }

    override suspend fun getJobDetails(jobId: String): Result<Job> {
        val response = webService.getJobDetails(jobId)
        return Result.success(response)
    }

    override suspend fun likeJob(jobId: Like): Result<Unit> {
        val response = webService.likeJob(jobId)
        return Result.success(response)
    }

    override suspend fun unlikeJob(jobId: Unlike): Result<Unit> {
        val response = webService.unlike(jobId)
        return Result.success(response)
    }
}