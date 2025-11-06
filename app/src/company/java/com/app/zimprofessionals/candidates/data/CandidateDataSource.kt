package com.app.zimprofessionals.candidates.data

import com.app.zimprofessionals.datasource.WebService
import javax.inject.Inject

class CandidateDataSource @Inject constructor(private val webService: WebService) :
    AbstractCandidateDataSource {
}