package com.app.zimprofessionals.apply.data

import com.app.zimprofessionals.model.Apply
import com.app.zimprofessionals.model.ApplyResponse
import com.app.zimprofessionals.util.wrapEspressoIdlingResource
import javax.inject.Inject

class ApplyRepository @Inject constructor(private val dataSource: AbstractApplyDataSource) :
    AbstractApplyRepository {

    override suspend fun apply(application: Apply): Result<ApplyResponse> =
        wrapEspressoIdlingResource {
            return@wrapEspressoIdlingResource dataSource.apply(application)
        }
}