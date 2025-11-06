package com.app.zimprofessionals

import android.content.Context
import com.app.zimprofessionals.auth.TEST_EXPIRATION
import com.app.zimprofessionals.auth.TEST_TOKEN
import com.app.zimprofessionals.datasource.WebService
import com.app.zimprofessionals.model.*
import okhttp3.RequestBody
import javax.inject.Inject

class MockWebService @Inject constructor(
    private val appContext: Context
) : WebService {

    private val testPrefs = appContext.getSharedPreferences("test", Context.MODE_PRIVATE)

    private var profile: Profile = Profile(
        firstName = "Test",
        lastName = "User",
        email = "testuser@testemail.com",
        profileImage = null,
        skill1Id = " 29c12b00-2560-4de0-b34d-252e41 cc9bd0",
        skill1Name = "Graphic Design",
        skill2Id = null,
        skill2Name = null,
        skill3Id = null,
        skill3Name = null,
        aboutMe = "Professional Summary",
        professionExperienceLevel = 1,
        aboutMeBrief = null,
        professionId = "61962f e4 -caa3 - 4007 - 9e df -d5fcd115218d",
        professionName = "Illustrator",
        currency = "USD",
        hourlyRate = 300
    )

    override suspend fun signUp(user: User): AuthResponse {
        return AuthResponse(TEST_TOKEN, TEST_EXPIRATION)
    }

    override suspend fun login(user: User): AuthResponse {
        return AuthResponse(TEST_TOKEN, TEST_EXPIRATION)
    }

    override suspend fun getJobs(): JobResponse {
        val jobs = listOf(
            Job(
                employerId = "a2db21db-2f5a-43b4-ae3a-2657245ede7c",
                employerIndustry = "Energy & Petroleum",
                employerFlagUrl = "https://www.flagsaustralia.com.au/images/Australia-1908-(blue)l.jpg",
                employerLocation = "Brisbane Australia",
                title = "Logo Designer",
                description = "We are looking for a creative logo design to participate in the branding of our next product.\n\nThe prospective candidate should be well versed in Adobe Illustrator.",
                amount = 2000.0f,
                currency = "USD",
                jobType = 1,
                skill1Id = "2efaee56-9cd7-4be7-81e3-ec06cf5b49ca",
                skill1Name = "Graphic Design",
                skill2Id = null,
                skill2Name = null,
                experienceLevel = 1,
                dateListed = null,
                applicationDeadline = " 2022-11-17T00:00:00",
                dateDeListed = null,
                status = 4,
                liked = testPrefs.getBoolean("liked", false),
                numberOfApplicants = 4,
                applicationId = testPrefs.getString("applicationId", null),
                id = "a0160c32-9980-4430-bdc7-fef21d3c9204"
            ),
            Job(
                employerId = "a2db21db-2f5a-43b4-ae3a-2657245ede7c",
                employerIndustry = "Energy & Petroleum",
                employerFlagUrl = "https://www.flagsaustralia.com.au/images/Australia-1908-(blue)l.jpg",
                employerLocation = "Brisbane Australia",
                title = "Illustrator",
                description = "We are looking for a creative illustrator design to participate in the branding of our next product.\n\nThe prospective candidate should be well versed in Adobe Illustrator.",
                amount = 2000.0f,
                currency = "USD",
                jobType = 2,
                skill1Id = "2efaee56-9cd7-4be7-81e3-ec06cf5b49ca",
                skill1Name = "Graphic Design",
                skill2Id = null,
                skill2Name = null,
                experienceLevel = 2,
                dateListed = null,
                applicationDeadline = " 2022-11-17T00:00:00",
                dateDeListed = null,
                status = 4,
                liked = testPrefs.getBoolean("liked2", false),
                numberOfApplicants = 4,
                applicationId = testPrefs.getString("applicationId", null),
                id = "a0160c42-9980-4430-bdc7-fef21d3c9204"
            )
        )
        return JobResponse(jobs)
    }

    override suspend fun getJobDetails(jobId: String): Job {
        val job = Job(
            employerId = "a2db21db-2f5a-43b4-ae3a-2657245ede7c",
            employerIndustry = "Energy & Petroleum",
            employerFlagUrl = "https://www.flagsaustralia.com.au/images/Australia-1908-(blue)l.jpg",
            employerLocation = "Brisbane Australia",
            title = "Logo Designer",
            description = "We are looking for a creative logo design to participate in the branding of our next product.\n\nThe prospective candidate should be well versed in Adobe Illustrator.",
            amount = 2000.0f,
            currency = "USD",
            jobType = 1,
            skill1Id = "2efaee56-9cd7-4be7-81e3-ec06cf5b49ca",
            skill1Name = "Graphic Design",
            skill2Id = null,
            skill2Name = null,
            experienceLevel = 1,
            dateListed = null,
            applicationDeadline = " 2022-11-17T00:00:00",
            dateDeListed = null,
            status = 4,
            liked = testPrefs.getBoolean("liked", false),
            numberOfApplicants = 4,
            applicationId = testPrefs.getString("applicationId", null),
            id = "a0160c32-9980-4430-bdc7-fef21d3c9204"
        )

        return job
    }

    override suspend fun likeJob(jobId: Like) {
        if (jobId.jobId == "a0160c42-9980-4430-bdc7-fef21d3c9204") {
            testPrefs.edit().putBoolean("liked2", true).apply()
        } else {
            testPrefs.edit().putBoolean("liked", true).apply()
        }

    }

    override suspend fun unlike(jobId: Unlike) {
        if (jobId.jobId == "a0160c42-9980-4430-bdc7-fef21d3c9204") {
            testPrefs.edit().putBoolean("liked2", false).apply()
        } else {
            testPrefs.edit().putBoolean("liked", false).apply()
        }
    }

    override suspend fun getProfile(): Profile {
        return profile
    }

    override suspend fun updateProfile(profile: Profile): Profile {
        return profile
    }

    override suspend fun apply(apply: Apply): ApplyResponse {
        val response = ApplyResponse(
            applicantId = "",
            jobId = " a0160c32-9980-4430-bdc7- fef21d3c9204",
            dateStarted = "2023-01-23T18:52:18.7524497",
            dateSubmitted = " 2023-01-23T18:52:18.7524835",
            dateWithdrawn = null,
            coverLetter = " Sample Application",
            id = "e2e84c4c-deb4-481d-bcbc-964778ec8a11"
        )

        testPrefs.edit().putString("applicationId", "e2e84c4c-deb4-481d-bcbc-964778ec8a11").apply()

        return response
    }

    override suspend fun getSkills(): List<Skill> {
        return listOf(
            Skill(
                name = "Financial Accounting",
                id = "379e317d-fbd4-4f60-a189-1033e87a396d",
                refId = 1,
                description = ""
            ),
            Skill(
                name = "Android Mobile Development",
                id = "29c12b00-2560-4de0-b34d-252e41cc9bd0",
                refId = 2,
                description = ""
            )
        )
    }

    override suspend fun updateProfilePicture(file: RequestBody): ProfilePicture {
        TODO("Not yet implemented")
    }

    override suspend fun getProfessions(): List<Profession> {
        return listOf(
            Profession(
                id = "61962fe4-caa3-4007-9edf-d5fcd115218d",
                name = "Illustrator"
            ),
            Profession(
                id = "2102ce7a-947c-400d-b352-ba38c830eece",
                name = "Software Engineer",
            )
        )
    }

    override suspend fun wakeUpServer() {
        TODO("Not yet implemented")
    }

    override suspend fun deleteAccount(comments: Comment): DeleteAccount {
        return DeleteAccount("", appContext.resources.getString(R.string.account_deleted), true)
    }
}
// TODO: Replace Mock Retrofit with fakes to reduce test flakiness