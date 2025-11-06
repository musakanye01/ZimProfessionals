package com.app.zimprofessionals.ext

import android.net.Uri
import androidx.core.app.ActivityCompat
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.app.zimprofessionals.BuildConfig
import java.io.File

fun Fragment.checkSelfPermissionCompat(permission: String) =
    ActivityCompat.checkSelfPermission(this.requireActivity(), permission)

fun Fragment.shouldShowRequestPermissionRationaleCompat(permission: String) =
    ActivityCompat.shouldShowRequestPermissionRationale(this.requireActivity(), permission)

fun FragmentActivity.createTemporaryFileUri(): Uri {
    val temporaryUserAvatar =
        File.createTempFile("company_logo", ".jpg",cacheDir).apply {
            createNewFile()
            deleteOnExit()
        }

    return FileProvider.getUriForFile(
        applicationContext,
        "${BuildConfig.APPLICATION_ID}.provider",
        temporaryUserAvatar
    )
}