package com.app.zimprofessionals.ext

import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.model.Job
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@RequiresApi(Build.VERSION_CODES.O)
fun Job.formatDateListed(): Job {
    dateListed?.let {
        val dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
        val currentLocalDateTime = LocalDateTime.now()
        val expirationLocalDateTime =
            LocalDateTime.parse(it, dateTimeFormatter)

        val daysSinceListed =
            ChronoUnit.DAYS.between(expirationLocalDateTime, currentLocalDateTime)
        val hoursSinceListed =
            ChronoUnit.HOURS.between(expirationLocalDateTime, currentLocalDateTime)
        val minutesSinceListed =
            ChronoUnit.MINUTES.between(expirationLocalDateTime, currentLocalDateTime)

        dateListed = if (minutesSinceListed <= 5) {
            "Just now"
        } else if (minutesSinceListed in 6..59) {
            "$minutesSinceListed minutes ago"
        } else if (minutesSinceListed in 60..1440) {
            "$hoursSinceListed hours ago"
        } else {
            "$daysSinceListed days ago"
        }
    }
    return this
}

@RequiresApi(Build.VERSION_CODES.O)
fun Job.formatApplicationDeadline(): Job {
    applicationDeadline?.let {
        val dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
        val formattedDeadline = LocalDateTime.parse(it, dateTimeFormatter)

        val deadlineFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy")
        applicationDeadline = formattedDeadline.format(deadlineFormatter)
    }
    return this
}