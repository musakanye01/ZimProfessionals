package com.app.zimprofessionals

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.app.zimprofessionals.auth.Auth
import com.google.android.gms.common.GoogleApiAvailabilityLight
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability

open class BaseActivity : AppCompatActivity() {

    protected lateinit var auth: Auth
    private val appUpdateManager get() = AppUpdateManagerFactory.create(applicationContext)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = (application as BaseApp).auth
    }

    fun resumeUpdateIfStalled() {
        val result = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this)
        if (result == GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE) {
            appUpdateManager
                .appUpdateInfo
                .addOnSuccessListener { appUpdateInfo ->
                    if (appUpdateInfo.updateAvailability()
                        == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS
                    ) {
                        // If an in-app update is already running, resume the update.
                        appUpdateManager.startUpdateFlowForResult(
                            appUpdateInfo,
                            AppUpdateType.IMMEDIATE,
                            this,
                            IN_APP_UPDATE_REQUEST_CODE
                        )
                    }
                }
        }
    }

    fun checkForAppUpdate() {
        val result = GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this)
        if (result == GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE) {

            val appUpdateInfoTask = appUpdateManager.appUpdateInfo

        appUpdateInfoTask.addOnSuccessListener { appUpdateInfo ->
            if (appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE
                && (appUpdateInfo.clientVersionStalenessDays() ?: -1) >= DAYS_FOR_IMMEDIATE_UPDATE
                && appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)
            ) {
                    appUpdateManager.startUpdateFlowForResult(
                        // Pass the intent that is returned by 'getAppUpdateInfo()'.
                        appUpdateInfo,
                        // Or 'AppUpdateType.FLEXIBLE' for flexible updates.
                        AppUpdateType.IMMEDIATE,
                        // The current activity making the update request.
                        this,
                        // Include a request code to later monitor this update request.
                        IN_APP_UPDATE_REQUEST_CODE
                    )
                }
            }
        }
    }
}

private const val DAYS_FOR_IMMEDIATE_UPDATE = 7
private const val IN_APP_UPDATE_REQUEST_CODE = 3456



