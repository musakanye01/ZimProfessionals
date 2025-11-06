package com.app.zimprofessionals.apply.data

import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.model.Apply
import com.app.zimprofessionals.model.ApplyResponse
import javax.inject.Inject

class TestApplyDataSource @Inject constructor(private val webService: WebService) :
    AbstractApplyDataSource {

    override suspend fun apply(application: Apply): Result<ApplyResponse> {
        val response = webService.apply(application)
        return Result.success(response)
    }
}