package com.app.zimprofessionals.model

import androidx.recyclerview.widget.DiffUtil

data class AddJob(
    var title: String,
    var description: String,
    var employerName: String = "",
    var employerLogo: String = "",
    var currency: String,
    var skill1Id: String? = null,
    var skill1Name: String? = null,
    var skill2Id: String? = null,
    var skill2Name: String? = null,
    var skill3Id: String? = null,
    var skill3Name: String? = null,
    var applicationDeadline: String? = null,
    var experienceLevel: Int,
    var jobType: Int,
    val dateListed: String? = null,
    var amount: Float,
    var status: Int
)

data class Like(
    var jobId: String
)

data class Unlike(
    var jobId: String
)

data class UpdateJob(
    var id: String,
    var title: String,
    var description: String,
    var amount: Float,
    var currency: String,
    var skill1Id: String? = null,
    var skill1Name: String? = null,
    var skill2Id: String? = null,
    var skill2Name: String? = null,
    var jobType: Int,
    var experienceLevel: Int,
    var status: Int,
    var applicationDeadline: String? = null,
    var dateListed: String? = null,
    var dateDeListed: String? = null
)

data class DeleteJob(
    var id: String, var Comments: String
)

data class Job(
    var employerId: String,
    var employerIndustry: String,
    var employerFlagUrl: String = "",
    var employerLocation: String = "",
    var title: String,
    var description: String,
    var amount: Float,
    var currency: String,
    var jobType: Int,
    var skill1Id: String? = null,
    var skill1Name: String? = null,
    var skill2Id: String? = null,
    var skill2Name: String? = null,
    var experienceLevel: Int,
    var dateListed: String? = null,
    var applicationDeadline: String? = null,
    var dateDeListed: String? = null,
    var status: Int,
    var liked: Boolean = false,
    var numberOfApplicants: Int = 0,
    var applicationId: String? = null,
    var id: String
) {
    companion object {
        val diffCallback = object : DiffUtil.ItemCallback<Job>() {

            override fun areItemsTheSame(oldItem: Job, newItem: Job): Boolean =
                oldItem.id == newItem.id


            override fun areContentsTheSame(oldItem: Job, newItem: Job): Boolean {
                return oldItem.employerId == newItem.employerId
                        && oldItem.applicationId == newItem.applicationId
                        && oldItem.employerIndustry == newItem.employerIndustry
                        && oldItem.title == newItem.title
                        && oldItem.description == newItem.description
                        && oldItem.employerLocation == newItem.employerLocation
                        && oldItem.amount == newItem.amount
                        && oldItem.currency == newItem.currency
                        && oldItem.skill1Id == newItem.skill1Id
                        && oldItem.skill2Id == newItem.skill2Id
                        && oldItem.liked == newItem.liked
                        && oldItem.jobType == newItem.jobType
                        && oldItem.experienceLevel == newItem.experienceLevel
                        && oldItem.dateListed == newItem.dateListed
                        && oldItem.applicationDeadline == newItem.applicationDeadline
                        && oldItem.dateDeListed == newItem.dateDeListed
                        && oldItem.status == newItem.status
            }
        }
    }
}

data class JobResponse(var items: List<Job>)

enum class JobType {
    NONE, FULL_TIME, PART_TIME, CASUAL, PROJECT
}
enum class Currency {
    NONE, USD, AUD
}

enum class JobStatus {
    NONE, NOT_LISTED, ACTIVE, ON_HOLD, CLOSED
}

enum class ExperienceLevel {
    Any,
    Entry,
    Mid,
    MidToSenior,
    Senior
}

enum class Rating {
    ANY, ONE_PLUS, TWO_PLUS, THREE_PLUS, FOUR_PLUS
}

enum class JobFilterType {
    ALL_JOBS, LIKED_JOBS
}


// TODO: Add the left out fields to the Job POJO e.g. liked jobs for the candidate and application deadline
// TODO: Fix PayType to JobType on the API and inquire about the status field (values)