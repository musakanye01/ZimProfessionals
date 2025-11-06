package com.app.zimprofessionals.di

import com.app.zimprofessionals.apply.data.AbstractApplyRepository
import com.app.zimprofessionals.apply.data.ApplyRepository
import com.app.zimprofessionals.auth.data.AbstractAuthRepository
import com.app.zimprofessionals.auth.data.AuthRepository
import com.app.zimprofessionals.jobs.data.AbstractJobRepository
import com.app.zimprofessionals.jobs.data.JobRepository
import com.app.zimprofessionals.profile.data.AbstractProfileRepository
import com.app.zimprofessionals.profile.data.ProfileRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@InstallIn(ViewModelComponent::class)
@Module
abstract class RepositoryModule {
    @Binds
    abstract fun bindAuthRepository(authRepository: AuthRepository): AbstractAuthRepository

    @Binds
    abstract fun bindJobRepository(jobRepository: JobRepository): AbstractJobRepository

    @Binds
    abstract fun bindProfileRepository(profileRepository: ProfileRepository): AbstractProfileRepository

    @Binds
    abstract fun bindApplyRepository(applyRepository: ApplyRepository): AbstractApplyRepository
}