package com.app.zimprofessionals.profile

import android.app.Activity
import android.app.Instrumentation
import android.content.Context
import android.content.Intent
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.fragment.app.FragmentContainerView
import androidx.navigation.Navigation
import androidx.navigation.testing.TestNavHostController
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onData
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.*
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent
import androidx.test.espresso.intent.matcher.IntentMatchers.hasFlags
import androidx.test.espresso.matcher.RootMatchers
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.auth.*
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.util.ActivityDataBindingIdlingResource
import com.app.zimprofessionals.util.EspressoIdlingResource
import com.app.zimprofessionals.util.monitorActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.hamcrest.CoreMatchers
import org.hamcrest.CoreMatchers.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class EditProfileFragmentTest {

    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var appContext: Context
    private lateinit var navController: TestNavHostController

    private val activityIdlingResource = ActivityDataBindingIdlingResource()

    private lateinit var auth: Auth
    private val authResponse = AuthResponse(TEST_TOKEN, TEST_EXPIRATION)
    private lateinit var scenario: ActivityScenario<MainActivity>

    @Before
    fun setUp() {
        appContext = ApplicationProvider.getApplicationContext()
        navController = TestNavHostController(appContext)
        auth = Auth(appContext)
        auth.login(authResponse)

        IdlingRegistry.getInstance().register(activityIdlingResource)
        IdlingRegistry.getInstance().register(EspressoIdlingResource.countingIdlingResource)
    }

    @After
    fun tearDown() {
        IdlingRegistry.getInstance().unregister(activityIdlingResource)
        IdlingRegistry.getInstance().unregister(EspressoIdlingResource.countingIdlingResource)
    }


    private fun navigateToProfileFragment() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
        activityIdlingResource.monitorActivity(scenario)

        scenario.onActivity {
            val navHost = it.findViewById<FragmentContainerView>(R.id.navHost)
            navController.setGraph(R.navigation.nav_graph)
            Navigation.setViewNavController(navHost, navController)
        }

        assertThat(
            navController.currentDestination?.id,
            CoreMatchers.`is`(R.id.dashboard)
        )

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
    }

    @Test
    fun editProfile_displays_profile_details() {
        navigateToProfileFragment()

        //click edit profile
        onView(withId(R.id.icon_edit_profile)).perform(click())

        //check that the displayed page is the editProfile fragment
        onView(
            allOf(
                isAssignableFrom(TextView::class.java),
                withParent(isAssignableFrom(Toolbar::class.java))
            )
        ).check(matches(withText(R.string.title_edit_profile)))

        onView(withId(R.id.email_address)).check(matches(withText(VALID_EMAIL)))
        onView(withId(R.id.firstName)).check(matches(withText(FIRST_NAME)))
        onView(withId(R.id.lastName)).check(matches(withText(LAST_NAME)))
        onView(withId(R.id.currency)).check(matches(withText("USD")))
        onView(withId(R.id.hourlyRate)).check(matches(withText("$HOURLY_RATE")))
        onView(withId(R.id.professions)).check(matches(withText("Illustrator")))
        onView(withId(R.id.professionLevel)).check(matches(withText("Entry")))
        onView(withId(R.id.skill1)).check(matches(withText("Android Mobile Development")))
        onView(withId(R.id.professionalSummary)).check(matches(withText(PROFESSIONAL_SUMMARY)))

        scenario.close()
    }

    @Test
    fun editProfile_updatesProfile() {
        navigateToProfileFragment()

        //click edit profile
        onView(withId(R.id.icon_edit_profile)).perform(click())

        //check that the displayed page is the editProfile fragment
        onView(
            allOf(
                isAssignableFrom(TextView::class.java),
                withParent(isAssignableFrom(Toolbar::class.java))
            )
        ).check(matches(withText(R.string.title_edit_profile)))

        onView(withId(R.id.user_avatar)).perform(click())

        //check the image_chooser_fragment_is_displayed
        onView(withId(R.id.title_profile_image)).check(matches(isDisplayed()))

        //dismiss the dialog
        onView(withId(R.id.title_profile_image)).perform(pressBack())

        onView(withId(R.id.email_address)).perform(
            clearText(),
            typeText(VALID_EMAIL),
            closeSoftKeyboard()
        )
        onView(withId(R.id.firstName)).perform(
            clearText(), typeText(FIRST_NAME),
            closeSoftKeyboard()
        )
        onView(withId(R.id.lastName)).perform(
            clearText(), typeText(LAST_NAME),
            closeSoftKeyboard()
        )

        onView(withId(R.id.currency)).perform(clearText(), click(), closeSoftKeyboard())
        onData(equalTo("USD")).inRoot(RootMatchers.isPlatformPopup()).perform(click())
        onView(withId(R.id.currency)).check(matches(withText(containsString("USD"))))
        onView(withId(R.id.hourlyRate)).perform(
            clearText(),
            typeText("$HOURLY_RATE"),
            closeSoftKeyboard()
        )

        onView(withId(R.id.professions)).perform(clearText(), click(), closeSoftKeyboard())
        onData(equalTo("Illustrator")).inRoot(RootMatchers.isPlatformPopup()).perform(click())

        onView(withId(R.id.professionLevel)).perform(swipeUp())
        onView(withId(R.id.professionLevel)).perform(swipeUp())

        onView(withId(R.id.professionLevel)).perform(clearText(), closeSoftKeyboard())
        onView(withId(R.id.professionLevel)).perform(click(), typeText("E"), closeSoftKeyboard())
        onData(equalTo("Entry")).inRoot(RootMatchers.isPlatformPopup())
            .perform(click())

        onView(withId(R.id.skill1)).perform(clearText(), closeSoftKeyboard())
        onView(withId(R.id.skill1)).perform(click(), closeSoftKeyboard())
        onData(equalTo("Android Mobile Development")).inRoot(RootMatchers.isPlatformPopup())
            .perform(click())

        onView(withId(R.id.skill1)).perform(swipeUp())
        onView(withId(R.id.skill2)).perform(swipeUp())
        onView(withId(R.id.skill3)).perform(swipeUp())
        onView(withId(R.id.professionalSummary)).perform(swipeUp())

        onView(withId(R.id.professionalSummary)).perform(
            clearText(),
            typeText(PROFESSIONAL_SUMMARY),
            closeSoftKeyboard()
        )

        onView(withId(R.id.professionalSummary)).perform(swipeDown())
        onView(withId(R.id.skill3)).perform(swipeDown())
        onView(withId(R.id.save)).perform(click())


        //check we are at the profile fragment now.
        onView(withId(R.id.icon_edit_profile)).check(matches(isDisplayed()))

        scenario.close()
    }

    @Test
    fun deleteAccount_deletes_account() {
        Intents.init()
        navigateToProfileFragment()

        //click edit profile
        onView(withId(R.id.icon_edit_profile)).perform(click())

        //check that the displayed page is the editProfile fragment
        onView(
            allOf(
                isAssignableFrom(TextView::class.java),
                withParent(isAssignableFrom(Toolbar::class.java))
            )
        ).check(matches(withText(R.string.title_edit_profile)))

        onView(withId(R.id.professionLevel)).perform(swipeUp())
        onView(withId(R.id.professionLevel)).perform(swipeUp())

        onView(withId(R.id.skill1)).perform(swipeUp())
        onView(withId(R.id.skill1)).perform(swipeUp())

        onView(withId(R.id.skill2)).perform(swipeUp())
        onView(withId(R.id.skill2)).perform(swipeUp())

        onView(withId(R.id.skill3)).perform(swipeUp())
        onView(withId(R.id.skill3)).perform(swipeUp())

        onView(withId(R.id.professionalSummary)).perform(swipeUp())
        onView(withId(R.id.professionalSummary)).perform(swipeUp())

        onView(withId(R.id.btn_delete_account)).perform(click())
        onView(withId(R.id.title_delete_account)).check(matches(isDisplayed()))
        onView(withId(R.id.text_comments)).perform(typeText("Comment"), closeSoftKeyboard())

        onView(withId(R.id.btn_confirm_deletion)).perform(click())
        onView(withId(R.id.title_account_deleted)).check(
            matches(
                allOf(
                    isDisplayed(),
                    withText(R.string.account_deleted)
                )
            )
        )

        intending(
            allOf(
                hasComponent("com.app.zimprofessionals.MainActivity"),
                hasFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            )
        ).respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, null))

        onView(withId(R.id.btn_dismiss)).perform(click())

        intended(
            allOf(
                hasComponent("com.app.zimprofessionals.MainActivity"),
                hasFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            ), times(2)
        )

        assertThat(auth.isLoggedIn(), `is`(false))

        release()
        scenario.close()
    }
}

const val HOURLY_RATE = 300
const val PROFESSIONAL_SUMMARY = "Professional Summary"
// TODO: User Activity Rule
// TODO: ImageChooser Test, Find a way to integrate it or test it separately