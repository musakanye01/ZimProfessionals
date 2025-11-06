package com.app.zimprofessionals.model

import androidx.recyclerview.widget.DiffUtil
import kotlin.String

data class Applicant(
    var applicantId: String? = null,
    var jobId: String? = null,
    var dateStarted: String? = null,
    var dateSubmitted: String? = null,
    var dateWithdrawn: String? = null,
    var coverLetter: String? = null,
    var profession: String? = null,
    var currency: String? = null,
    var hourlyRate: Float? = null,
    var aboutMeBrief: String? = null,
    var lastName: String? = null,
    var firstName: String? = null,
    var id: String? = null
) {
    companion object {
        val diffCallback = object : DiffUtil.ItemCallback<Applicant>() {

            override fun areItemsTheSame(oldItem: Applicant, newItem: Applicant): Boolean =
                oldItem.id == newItem.id


            override fun areContentsTheSame(oldItem: Applicant, newItem: Applicant): Boolean {
                return oldItem.applicantId == newItem.applicantId
                        && oldItem.jobId == newItem.jobId
                        && oldItem.dateStarted == newItem.dateStarted
                        && oldItem.dateSubmitted == newItem.dateSubmitted
                        && oldItem.dateWithdrawn == newItem.dateWithdrawn
                        && oldItem.coverLetter == newItem.coverLetter
                        && oldItem.currency == newItem.currency
                        && oldItem.profession == newItem.profession
                        && oldItem.hourlyRate == newItem.hourlyRate
                        && oldItem.aboutMeBrief == newItem.aboutMeBrief
                        && oldItem.lastName == newItem.lastName
                        && oldItem.firstName == newItem.firstName
            }
        }
    }
}

data class ApplicantResponse(var items: List<Applicant>)
