package com.app.zimprofessionals.applicants.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.ext.formatDateTime
import com.app.zimprofessionals.model.ApplicantResponse
import javax.inject.Inject


class ApplicantsRepository @Inject constructor(private val dataSource: AbstractApplicantsDataSource) :
    AbstractApplicantsRepository {

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun viewApplicants(jobId: String): Result<ApplicantResponse> {
        val result = dataSource.viewApplicants(jobId)

        result.getOrElse {
            return Result.failure(it)
        }.items.forEach { job ->
            job.run { formatDateTime() }
        }

        return result
    }

}