package com.app.zimprofessionals.jobs

import android.content.Context
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ActivityScenario.launch
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.PerformException
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions.actionOnHolderItem
import androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.auth.Auth
import com.app.zimprofessionals.auth.TEST_EXPIRATION
import com.app.zimprofessionals.auth.TEST_TOKEN
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.util.*
import com.app.zimprofessionals.util.HasDrawableMatcher.hasDrawable
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.hamcrest.CoreMatchers.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@LargeTest
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class JobFragmentTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get: Rule(order = 1)
    val instantExecutor = InstantTaskExecutorRule()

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
    fun navigateToJobs_displays_jobs() {
        scenario = launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)

        //click on the jobs tab
        onView(bottomNavItemMatcher(R.string.title_jobs)).check(matches(isDisplayed()))
        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).perform(click())

        onView(withId(R.id.text_job_title)).check(matches(withText("Logo Designer")))
        scenario.close()
    }

    @Test
    fun user_can_like_job() {
        scenario = launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)

        //click on the jobs tab
        onView(bottomNavItemMatcher(R.string.title_jobs)).check(matches(isDisplayed()))
        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).perform(click())

        onView(withId(R.id.icon_like_job)).perform(click())
        onView(withId(R.id.icon_like_job)).check(matches(hasDrawable(R.drawable.ic_thumbs_up_outlined)))
        scenario.close()
    }

    @Test
    fun user_can_view_job_details() {
        scenario = launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)

        onView(bottomNavItemMatcher(R.string.title_jobs)).check(matches(isDisplayed()))
        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).perform(click())

        onView(withId(R.id.list_jobs)).perform(
            actionOnItemAtPosition<JobAdapter.ViewHolder>(
                0,
                click()
            )
        )

        scenario.close()

    }

    @Test
    fun user_can_filter_liked_or_unliked_jobs() {
        scenario = launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)

        //click on the jobs tab
        onView(bottomNavItemMatcher(R.string.title_jobs)).check(matches(isDisplayed()))
        onView(allOf(withContentDescription(R.string.title_jobs), isDisplayed())).perform(click())

        // like the second job
        onView(withId(R.id.list_jobs)).perform(
            actionOnHolderItem(
                allOf(
                    ItemViewMatcher.withId(R.id.text_job_title),
                    ItemViewMatcher.withText("Illustrator")
                ),
                ChildViewAction.clickOnChildViewWithId(R.id.icon_like_job)
            )
        )

        val filterOptions = appContext.resources.getStringArray(R.array.filter_options)
        val likedJobs = filterOptions[1]
        assertThat(likedJobs, `is`("Liked Jobs"))

//        filter the jobs
        onView(withId(R.id.filter_jobs_spinner)).perform(click())
        onData(allOf(instanceOf(String::class.java), `is`(likedJobs))).perform(click())
        onView(withId(R.id.filter_jobs_spinner)).check(
            matches(
                withSpinnerText(
                    containsString(
                        likedJobs
                    )
                )
            )
        )

//        verify
        onView(withId(R.id.list_jobs)).perform(
            actionOnItemAtPosition<JobAdapter.ViewHolder>(
                0,
                click()
            )
        )
        try {
            onView(withId(R.id.list_jobs)).perform(
                actionOnItemAtPosition<JobAdapter.ViewHolder>(
                    1,
                    click()
                )
            )
        } catch (exception: Exception) {
            assertThat(exception, `is`(instanceOf(PerformException::class.java)))
        }


        scenario.close()
    }
}
