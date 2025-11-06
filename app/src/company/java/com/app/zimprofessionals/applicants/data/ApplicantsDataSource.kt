package com.app.zimprofessionals.applicants.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.ApplicantResponse
import javax.inject.Inject

class ApplicantsDataSource @Inject constructor(private val webService: WebService) :
    AbstractApplicantsDataSource {

    override suspend fun viewApplicants(jobId: String): Result<ApplicantResponse> {
        return try {
            val request = webService.viewApplicants(jobId)
            Result.success(request)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }
}

