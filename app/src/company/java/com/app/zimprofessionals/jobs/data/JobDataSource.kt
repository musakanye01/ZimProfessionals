package com.app.zimprofessionals.jobs.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.*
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

    override suspend fun postJob(job: AddJob): Result<Job> {
        return try {
            val request = webService.postJob(job)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun getJob(jobId: String): Result<Job> {
        return try {
            val request = webService.getJob(jobId)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun deleteJob(job: DeleteJob) {
        try {
            val request = webService.deleteJob(job)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun updateJobDetails(job: UpdateJob): Result<Job> {
        return try {
            val request = webService.updateJobDetails(job)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }

    override suspend fun getSkills(): Result<List<Skill>> {
        return try {
            val request = webService.getSkills()
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }
}
