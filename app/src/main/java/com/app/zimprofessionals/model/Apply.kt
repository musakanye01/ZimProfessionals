package com.app.zimprofessionals.model

data class Apply(
    var jobId: String, var coverLetter: String
)

data class ApplyResponse(
    var applicantId: String,
    var jobId: String,
    var dateStarted: String? = null,
    var dateSubmitted: String? = null,
    var dateWithdrawn: String? = null,
    var coverLetter: String? = null,
    var id: String
)