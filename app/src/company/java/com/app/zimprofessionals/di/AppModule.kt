package com.app.zimprofessionals.di

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.auth.Auth
import com.app.zimprofessionals.auth.COMPANY_INFO_PREFS
import com.app.zimprofessionals.auth.TOKEN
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
    fun provideWebService(client: OkHttpClient.Builder): WebService {

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client.build())
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(WebService::class.java)
    }

    @Provides
    fun provideOkHttpClient(interceptor: AuthInterceptor): OkHttpClient.Builder {
        return OkHttpClient().newBuilder().addInterceptor(interceptor)
    }

    @Provides
    fun provideAuthInterceptor(@ApplicationContext context: Context): AuthInterceptor {
        val preferences = context.getSharedPreferences(COMPANY_INFO_PREFS, Context.MODE_PRIVATE)
        val token = preferences.getString(TOKEN, null)

        return AuthInterceptor(token)
    }


    @RequiresApi(Build.VERSION_CODES.O)
    @Provides
    fun provideAuth(@ApplicationContext context: Context) = Auth(context)

}
