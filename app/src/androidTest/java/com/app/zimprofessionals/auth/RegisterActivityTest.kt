package com.app.zimprofessionals.auth

import android.content.Context
import android.content.Intent
import androidx.core.os.bundleOf
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.init
import androidx.test.espresso.intent.Intents.release
import androidx.test.espresso.intent.matcher.IntentMatchers
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.app.zimprofessionals.model.AuthResponse
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.hamcrest.CoreMatchers
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@HiltAndroidTest
class RegisterActivityTest {

    @get: Rule
    val hiltRule = HiltAndroidRule(this)

    private lateinit var auth: Auth
    private lateinit var appContext: Context

    @Before
    fun setUp() {
        appContext = ApplicationProvider.getApplicationContext()
        auth = Auth(appContext)
    }

    @Test
    fun testFragmentResultListener() {
        val scenario = ActivityScenario.launch(RegisterActivity::class.java)
        //initialize intents
        init()

        scenario.onActivity { activity ->
            val expectedResult = AuthResponse(TEST_TOKEN, TEST_EXPIRATION)
            activity.supportFragmentManager.setFragmentResult(
                USER_RESPONSE,
                bundleOf(USER_RESPONSE to expectedResult)
            )

            assertThat(activity.authResult, `is`(expectedResult))
            assertThat(auth.isLoggedIn(), `is`(true))
        }
        //assertThat the intent is to start the main activity is called
        Intents.intended(
            CoreMatchers.allOf(
                IntentMatchers.hasComponent("com.app.zimprofessionals.MainActivity"),
                IntentMatchers.hasFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )
        )
        //release intents
        release()
        scenario.close()
    }
}