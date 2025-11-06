package com.app.zimprofessionals

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.auth.Auth

open class BaseApp : Application() {
    lateinit var auth: Auth

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate() {
        super.onCreate()
        auth = Auth(applicationContext)
    }
}