package com.app.zimprofessionals.apply.data

import android.util.Log
import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.ext.onFailure
import com.app.zimprofessionals.model.Apply
import com.app.zimprofessionals.model.ApplyResponse
import javax.inject.Inject

class ApplyDataSource @Inject constructor(private val webService: WebService) :
    AbstractApplyDataSource {

    override suspend fun apply(application: Apply): Result<ApplyResponse> {
        return try {
            val result = webService.apply(application)
            Result.success(result)
        } catch (error: Throwable) {
            Result.failure(error.onFailure())
        }
    }
}