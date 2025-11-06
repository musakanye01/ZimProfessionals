package com.app.zimprofessionals.jobs.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.JobResponse
import com.app.zimprofessionals.model.Like
import com.app.zimprofessionals.model.Unlike
import javax.inject.Inject


class JobDataSource @Inject constructor(private val webService: WebService) :
    AbstractJobDataSource {

    override suspend fun getJobs(): Result<JobResponse> {
        return try {
            val request = webService.getJobs()
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun getJobDetails(jobId: String): Result<Job> {
        return try {
            val request = webService.getJobDetails(jobId)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun likeJob(jobId: Like): Result<Unit> {
        return try {
            val request = webService.likeJob(jobId)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun unlikeJob(jobId: Unlike): Result<Unit> {
        return try {
            val request = webService.unlike(jobId)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }
}