package com.app.zimprofessionals.candidates.data

import javax.inject.Inject

class CandidateRepository @Inject constructor(private val dataSource: AbstractCandidateDataSource) :
    AbstractCandidateRepository {
}