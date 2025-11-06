package com.app.zimprofessionals.di

import com.app.zimprofessionals.apply.data.AbstractApplyDataSource
import com.app.zimprofessionals.apply.data.ApplyDataSource
import com.app.zimprofessionals.auth.data.AbstractAuthDataSource
import com.app.zimprofessionals.auth.data.AuthDataSource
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
abstract class ProfileDataSourceModule {
    @Binds
    abstract fun bindProfileDataSource(profileDataSource: ProfileDataSource): AbstractProfileDataSource
}

@InstallIn(ViewModelComponent::class)
@Module
abstract class AuthDataSourceModule {
    @Binds
    abstract fun bindAuthDataSource(authDataSource: AuthDataSource): AbstractAuthDataSource
}

@InstallIn(ViewModelComponent::class)
@Module
abstract class JobDataSourceModule {
    @Binds
    abstract fun bindJobDataSource(jobDataSource: JobDataSource): AbstractJobDataSource
}

@InstallIn(ViewModelComponent::class)
@Module
abstract class ApplyDataSourceModule {

    @Binds
    abstract fun bindApplyDataSource(applyDataSource: ApplyDataSource): AbstractApplyDataSource
}