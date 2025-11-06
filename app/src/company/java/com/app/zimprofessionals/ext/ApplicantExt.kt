package com.app.zimprofessionals.ext

import android.os.Build
import androidx.annotation.RequiresApi
import com.app.zimprofessionals.model.Applicant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@RequiresApi(Build.VERSION_CODES.O)
fun Applicant.formatDateTime() {
    dateSubmitted?.let {
        val dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME

        val currentZonedDateTime = LocalDateTime.now(ZoneId.systemDefault())
        val dateSubmittedZoned =
            LocalDateTime.parse(dateSubmitted, dateTimeFormatter)

        val daysSinceListed =
            ChronoUnit.DAYS.between(dateSubmittedZoned, currentZonedDateTime)
        val hoursSinceListed =
            ChronoUnit.HOURS.between(dateSubmittedZoned, currentZonedDateTime)
        val minutesSinceListed =
            ChronoUnit.MINUTES.between(dateSubmittedZoned, currentZonedDateTime)

        dateSubmitted = if (minutesSinceListed <= 5) {
            "Just now"
        } else if (minutesSinceListed in 6..59) {
            "$minutesSinceListed minutes ago"
        } else if (minutesSinceListed in 60..1440) {
            "$hoursSinceListed hours ago"
        } else {
            "$daysSinceListed days ago"
        }
    }
}

// TODO:  bug fix.