package com.app.zimprofessionals.di

import android.content.Context
import com.app.zimprofessionals.auth.TOKEN
import com.app.zimprofessionals.auth.USER_INFO_PREFS
import com.app.zimprofessionals.datasource.AuthInterceptor
import com.app.zimprofessionals.datasource.BASE_URL
import com.app.zimprofessionals.datasource.WebService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Qualifier

@InstallIn(SingletonComponent::class)
@Module
object AppModule {
    @Qualifier
    @Retention(AnnotationRetention.RUNTIME)
    annotation class IoDispatcher

    @Provides
    @IoDispatcher
    fun provideIoDispatcher(): CoroutineDispatcher = Dispatchers.IO

    @Provides
    fun provideWebService(client: OkHttpClient): WebService {

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(WebService::class.java)
    }

    @Provides
    fun provideOkHttpClient(interceptor: AuthInterceptor): OkHttpClient {
        return OkHttpClient().newBuilder().addInterceptor(interceptor).build()
    }

    @Provides
    fun provideAuthInterceptor(@ApplicationContext context: Context): AuthInterceptor {
        val preferences = context.getSharedPreferences(USER_INFO_PREFS, Context.MODE_PRIVATE)
        val token = preferences.getString(TOKEN, null)

        return AuthInterceptor(token)
    }
}
