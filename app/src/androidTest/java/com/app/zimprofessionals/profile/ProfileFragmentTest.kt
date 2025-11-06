package com.app.zimprofessionals.profile

import android.content.Context
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.fragment.app.FragmentContainerView
import androidx.navigation.Navigation
import androidx.navigation.testing.TestNavHostController
import androidx.test.core.app.ActivityScenario.launch
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.action.ViewActions.click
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
import com.app.zimprofessionals.util.monitorActivity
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
class ProfileFragmentTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 2)
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var auth: Auth
    private lateinit var appContext: Context
    private lateinit var authResponse: AuthResponse
    private lateinit var navController: TestNavHostController

    private val activityIdlingResource = ActivityDataBindingIdlingResource()

    @Before
    fun setUp() {
        appContext = ApplicationProvider.getApplicationContext()
        authResponse = AuthResponse(TEST_TOKEN, TEST_EXPIRATION)
        navController = TestNavHostController(appContext)
        auth = Auth(appContext)
        auth.login(authResponse)

        IdlingRegistry.getInstance().register(EspressoIdlingResource.countingIdlingResource)
        IdlingRegistry.getInstance().register(activityIdlingResource)
    }

    @After
    fun tearDown() {
        IdlingRegistry.getInstance().unregister(EspressoIdlingResource.countingIdlingResource)
        IdlingRegistry.getInstance().unregister(activityIdlingResource)
    }

    @Test
    fun navigateToProfileFragment_userViews_profile() {
        val scenario = launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)

        scenario.onActivity {
            val navHost = it.findViewById<FragmentContainerView>(R.id.navHost)
            navController.setGraph(R.navigation.nav_graph)
            Navigation.setViewNavController(navHost, navController)
        }

        assertThat(navController.currentDestination?.id, `is`(R.id.dashboard))

        //check bottomNav is displayed
        onView(withId(R.id.bottomNav)).check(matches(isDisplayed()))

        //click on the profile tab
        onView(
            allOf(
                withContentDescription(R.string.title_profile),
                isDisplayed()
            )
        ).perform(click())

        //check the profile fragment is displayed by checking any of the views in the page
        onView(withId(R.id.user_profile_picture)).check(matches(isDisplayed()))
        onView(withId(R.id.icon_edit_profile)).check(matches(isDisplayed()))

        scenario.close()
    }


}