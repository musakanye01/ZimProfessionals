package com.app.zimprofessionals.jobs.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.ext.formatApplicationDeadline
import com.app.zimprofessionals.ext.formatDateListed
import com.app.zimprofessionals.model.*
import com.app.zimprofessionals.profile.data.AbstractProfileDataSource
import com.app.zimprofessionals.util.wrapEspressoIdlingResource
import javax.inject.Inject

class JobRepository @Inject constructor(
    private val profileDataSource: AbstractProfileDataSource,
    private val dataSource: AbstractJobDataSource
) :
    AbstractJobRepository {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getJobs(filterType: JobFilterType): Result<JobResponse> =
        wrapEspressoIdlingResource {
            val result = dataSource.getJobs()

            //format the dateListed
            result.getOrElse {
                return Result.failure(it)
            }.items.forEach { job ->
                job.run { formatDateListed() }
            }

            // match jobs to a candidate's skills or professions
            val profileDetails = getUserProfile().getOrElse {
                return Result.failure(it)
            }

            //try to be more flexible here
            val filteredJobs = result.getOrElse {
                return Result.failure(it)
            }.items.filter { job -> matchJobSkills(job, profileDetails) }


            return@wrapEspressoIdlingResource when (filterType) {
                JobFilterType.ALL_JOBS -> {
                    if (filteredJobs.isEmpty()) {
                        result
                    } else {
                        Result.success(JobResponse(filteredJobs))
                    }
                }
                JobFilterType.LIKED_JOBS -> {
                    val likedJobs = filteredJobs.filter { job -> job.liked }
                    Result.success(JobResponse(likedJobs))
                }
            }
        }

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getJobDetails(jobId: String): Result<Job> = wrapEspressoIdlingResource {
        val result = dataSource.getJobDetails(jobId)

        result.getOrElse {
            return Result.failure(it)
        }.run {
            formatDateListed()
            formatApplicationDeadline()
        }

        return@wrapEspressoIdlingResource result
    }

    override suspend fun likeJob(jobId: Like): Result<Unit> = dataSource.likeJob(jobId)

    override suspend fun unlikeJob(jobId: Unlike): Result<Unit> = dataSource.unlikeJob(jobId)

    override suspend fun getAppliedJobs(): Result<JobResponse> = wrapEspressoIdlingResource {
        val result = dataSource.getJobs()

        val filteredResult = result.getOrElse {
            return Result.failure(it)
        }.items.filterNot { job ->
            job.applicationId.isNullOrBlank()
        }
        return@wrapEspressoIdlingResource Result.success(JobResponse(filteredResult))
    }

    private suspend fun getUserProfile(): Result<Profile> = profileDataSource.getProfile()

    private fun matchJobSkills(job: Job, profile: Profile): Boolean {
        return if (!job.skill1Name.isNullOrBlank()) {
            job.skill1Name.equals(profile.skill1Name)
                    || job.skill1Name.equals(profile.skill2Name)
                    || job.skill1Name.equals(profile.skill3Name)
        } else if (!job.skill2Name.isNullOrBlank()) {
            job.skill2Name.equals(profile.skill1Name)
                    || job.skill2Name.equals(profile.skill2Name)
                    || job.skill2Name.equals(profile.skill3Name)

        } else {
            job.title == profile.professionName
                    || job.title == profile.skill1Name
                    || job.title == profile.skill2Name
        }
    }

}

// TODO: DeSugaring api to support earlier versions of android

