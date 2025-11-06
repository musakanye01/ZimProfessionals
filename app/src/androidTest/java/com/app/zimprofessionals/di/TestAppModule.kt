package com.app.zimprofessionals.di

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.MockWebService
import com.app.zimprofessionals.auth.Auth
import com.app.zimprofessionals.datasource.WebService
import dagger.Module
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [AppModule::class]
)
object TestAppModule {
    @Provides
    fun provideWebService(@ApplicationContext context: Context): WebService {
        return MockWebService(context)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    @Provides
    fun provideAuth(@ApplicationContext context: Context) = Auth(context)
}


