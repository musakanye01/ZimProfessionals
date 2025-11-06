package com.app.zimprofessionals.di

import com.app.zimprofessionals.applicants.data.AbstractApplicantsDataSource
import com.app.zimprofessionals.applicants.data.ApplicantsDataSource
import com.app.zimprofessionals.auth.data.AbstractAuthDataSource
import com.app.zimprofessionals.auth.data.AuthRemoteDataSource
import com.app.zimprofessionals.jobs.data.AbstractJobDataSource
import com.app.zimprofessionals.jobs.data.JobDataSource
import com.app.zimprofessionals.profile.data.AbstractProfileDataSource
import com.app.zimprofessionals.profile.data.ProfileDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@InstallIn(ViewModelComponent::class)
@Module
abstract class DataSourceModule {

    @Binds
    abstract fun bindAuthDataSource(authDataSource: AuthRemoteDataSource): AbstractAuthDataSource

    @Binds
    abstract fun bindJobDataSource(jobDataSource: JobDataSource): AbstractJobDataSource

    @Binds
    abstract fun bindApplicantDataSource(applicantsDataSource: ApplicantsDataSource): AbstractApplicantsDataSource

    @Binds
    abstract fun bindProfileDataSource(profileDataSource: ProfileDataSource): AbstractProfileDataSource
}