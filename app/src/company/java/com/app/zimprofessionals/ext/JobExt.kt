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
            LocalDateTime.parse(dateListed, dateTimeFormatter)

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

// Use  index 0 to get the formatted Date and index 1 to get the instant
@RequiresApi(Build.VERSION_CODES.O)
fun Job.formatApplicationDeadline(): List<String?> {
    val deadlineInstant = applicationDeadline

    applicationDeadline.run {
        val dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME
        val formattedDeadline = LocalDateTime.parse(this, dateTimeFormatter)

        val deadlineFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy")
        deadlineFormatter.format(formattedDeadline)
    }
    return listOf(applicationDeadline, deadlineInstant)
}

