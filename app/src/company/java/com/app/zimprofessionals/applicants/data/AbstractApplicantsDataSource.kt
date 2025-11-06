package com.app.zimprofessionals.applicants.data

import com.app.zimprofessionals.model.ApplicantResponse

interface AbstractApplicantsDataSource {
    suspend fun viewApplicants(jobId: String): Result<ApplicantResponse>
}