package com.app.zimprofessionals.apply.data

import com.app.zimprofessionals.model.Apply
import com.app.zimprofessionals.model.ApplyResponse

interface AbstractApplyRepository {
    suspend fun apply(application: Apply): Result<ApplyResponse>
}