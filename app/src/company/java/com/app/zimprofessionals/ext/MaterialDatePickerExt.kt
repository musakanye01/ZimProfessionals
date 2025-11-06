package com.app.zimprofessionals.ext

import android.os.Build
import androidx.annotation.RequiresApi
import com.google.android.material.datepicker.MaterialDatePicker
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
fun MaterialDatePicker<Long>.formatSelection(): List<String?> {
    var deadlineInstant: String? = null
    var applicationDeadline: String? = null

    selection?.let {
        val deadlineFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy")
        val applicationDeadlineInstance = Instant.ofEpochMilli(it)
        val deadline = LocalDateTime.ofInstant(
            applicationDeadlineInstance, ZoneId.systemDefault()
        )

        applicationDeadline = deadlineFormatter.format(deadline)
        deadlineInstant = "$applicationDeadlineInstance"
    }
    return listOf(applicationDeadline, deadlineInstant)
}