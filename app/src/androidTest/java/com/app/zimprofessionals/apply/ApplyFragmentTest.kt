package com.app.zimprofessionals.apply

import android.content.Context
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.auth.Auth
import com.app.zimprofessionals.auth.TEST_EXPIRATION
import com.app.zimprofessionals.auth.TEST_TOKEN
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.util.ActivityDataBindingIdlingResource
import com.app.zimprofessionals.util.EspressoIdlingResource
import com.app.zimprofessionals.util.bottomNavItemMatcher
import com.app.zimprofessionals.util.monitorActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.not
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ApplyFragmentTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)
    private val activityIdlingResource = ActivityDataBindingIdlingResource()

    private lateinit var appContext: Context
    private lateinit var auth: Auth
    private val authResponse = AuthResponse(TEST_TOKEN, TEST_EXPIRATION)
    private lateinit var scenario: ActivityScenario<MainActivity>

    @Before
    fun setUp() {
        appContext = ApplicationProvider.getApplicationContext()
        auth = Auth(appContext)
        auth.login(authResponse)
        IdlingRegistry.getInstance().register(activityIdlingResource)
        IdlingRegistry.getInstance().register(EspressoIdlingResource.countingIdlingResource)
        appContext.getSharedPreferences("test", Context.MODE_PRIVATE).edit().clear().apply()
    }

    @After
    fun tearDown() {
        IdlingRegistry.getInstance().unregister(activityIdlingResource)
        IdlingRegistry.getInstance().unregister(EspressoIdlingResource.countingIdlingResource)
        appContext.getSharedPreferences("test", Context.MODE_PRIVATE).edit().clear().apply()
    }


    @Test
    fun user_can_successfully_apply_for_job_and_not_reapply_again() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)


        //click on the jobs tab
        onView(bottomNavItemMatcher(R.string.title_jobs)).check(matches(isDisplayed()))
        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).perform(click())
        onView(withId(R.id.btn_apply)).perform(click())

        onView(
            allOf(
                isAssignableFrom(TextView::class.java),
                withParent(isAssignableFrom(Toolbar::class.java))
            )
        ).check(matches(withText(R.string.title_cover_letter)))

        onView(withId(R.id.coverLetter)).perform(
            typeText("Sample Cover Letter"),
            closeSoftKeyboard()
        )

        onView(withId(R.id.apply)).perform(click())

        onView(withId(R.id.bottomNav))
            .check(matches(isDisplayed()))

        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).check(
            matches(
                isSelected()
            )
        )

        onView(withId(R.id.btn_apply)).check(matches(not(isEnabled())))
        scenario.close()
    }

    @Test
    fun user_can_view_their_applied_jobs() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)

        //click on the jobs tab
        onView(bottomNavItemMatcher(R.string.title_jobs)).check(matches(isDisplayed()))
        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).perform(click())
        onView(withId(R.id.btn_apply)).perform(click())

        onView(
            allOf(
                isAssignableFrom(TextView::class.java),
                withParent(isAssignableFrom(Toolbar::class.java))
            )
        ).check(matches(withText(R.string.title_cover_letter)))

        onView(withId(R.id.coverLetter)).perform(
            typeText("Sample Cover Letter"),
            closeSoftKeyboard()
        )

        onView(withId(R.id.apply)).perform(click())

        onView(withId(R.id.bottomNav))
            .check(matches(isDisplayed()))

        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).check(
            matches(
                isSelected()
            )
        )

        onView(withId(R.id.btn_apply)).check(matches(not(isEnabled())))
        onView(
            allOf(
                withContentDescription(R.string.title_dashboard),
                isDisplayed()
            )
        ).perform(click())

        onView(withId(R.id.text_job_title)).check(
            matches(
                allOf(
                    isDisplayed(),
                    withText("Logo Designer")
                )
            )
        )
        scenario.close()
    }

}