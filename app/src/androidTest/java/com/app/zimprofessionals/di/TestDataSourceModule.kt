package com.app.zimprofessionals.di

import com.app.zimprofessionals.apply.data.AbstractApplyDataSource
import com.app.zimprofessionals.apply.data.TestApplyDataSource
import com.app.zimprofessionals.auth.data.AbstractAuthDataSource
import com.app.zimprofessionals.auth.data.TestAuthDataSource
import com.app.zimprofessionals.jobs.data.AbstractJobDataSource
import com.app.zimprofessionals.jobs.data.TestJobDataSource
import com.app.zimprofessionals.profile.data.AbstractProfileDataSource
import com.app.zimprofessionals.profile.data.TestProfileDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [AuthDataSourceModule::class]
)
abstract class TestAuthDataSourceModule {
    @Binds
    abstract fun bindAuthDataSource(dataSource: TestAuthDataSource): AbstractAuthDataSource
}

@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [ProfileDataSourceModule::class]
)
@Module
abstract class TestProfileDataSourceModule {
    @Binds
    abstract fun bindProfileDataSource(dataSource: TestProfileDataSource): AbstractProfileDataSource
}

@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [JobDataSourceModule::class]
)
@Module
abstract class TestJobDataSourceModule {
    @Binds
    abstract fun bindJobDataSource(jobDataSource: TestJobDataSource): AbstractJobDataSource
}

@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [ApplyDataSourceModule::class]
)
@Module
abstract class TestApplyDataSourceModule {

    @Binds
    abstract fun bindApplyDataSource(applyDataSource: TestApplyDataSource): AbstractApplyDataSource
}