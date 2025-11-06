package com.app.zimprofessionals.applicants.data

import com.app.zimprofessionals.model.ApplicantResponse

interface AbstractApplicantsRepository {
    suspend fun viewApplicants(jobId: String): Result<ApplicantResponse>
}