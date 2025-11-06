package com.app.zimprofessionals.jobs.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.ext.formatDateListed
import com.app.zimprofessionals.model.*
import javax.inject.Inject

class JobRepository @Inject constructor(private val dataSource: AbstractJobDataSource) :
    AbstractJobRepository {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getJobs(): Result<JobResponse> {
        val result = dataSource.getJobs()

        result.getOrElse {
            return Result.failure(it)
        }.items.forEach { job ->
            job.run { formatDateListed() }
        }

        return result
    }

    override suspend fun postJob(job: AddJob): Result<Job> = dataSource.postJob(job)

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getJob(jobId: String): Result<Job> = dataSource.getJob(jobId)


    override suspend fun deleteJob(job: DeleteJob) = dataSource.deleteJob(job)

    override suspend fun updateJobDetails(job: UpdateJob): Result<Job> =
        dataSource.updateJobDetails(job)

    override suspend fun getSkills(): Result<List<Skill>> = dataSource.getSkills()
}