package com.app.zimprofessionals.auth

import android.content.Context
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.app.zimprofessionals.R
import com.app.zimprofessionals.launchFragmentInHiltContainer
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.util.DataBindingIdlingResourceRule
import com.app.zimprofessionals.util.ErrorMatcher.withErrorText
import com.app.zimprofessionals.util.EspressoIdlingResource
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.hamcrest.CoreMatchers.`is`
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class LoginFragmentTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    private lateinit var appContext: Context

    @Rule(order = 1)
    @JvmField
    val dataBindingIdlingResource = DataBindingIdlingResourceRule()

    @get:Rule(order = 2)
    val instantExecutorRule = InstantTaskExecutorRule()

    lateinit var auth: Auth

    @Before
    fun setUp() {
        appContext = ApplicationProvider.getApplicationContext()
        auth = Auth(appContext)
        IdlingRegistry.getInstance().register(EspressoIdlingResource.countingIdlingResource)
    }

    @After
    fun tearDown() {
        IdlingRegistry.getInstance().unregister(EspressoIdlingResource.countingIdlingResource)
    }

    @Test
    fun loginWithEmptyFields_displays_error() {
        // launch the login Activity
        launchFragmentInHiltContainer<LoginFragment>(
            themeResId = R.style.Theme_ZimProfessionals
        ) {
            dataBindingIdlingResource.monitorFragment(this)
        }
        //login with empty fields and error is displayed in the email field
        onView(withId(R.id.btnLogin)).perform(click())
        onView(withId(R.id.inputEmailAddress)).check(
            matches(
                withErrorText(
                    appContext.resources.getString(
                        R.string.error_empty_field
                    )
                )
            )
        )
    }

    @Test
    fun loginWithEmptyPassword_displays_error() {
        // launch the login Fragment
        launchFragmentInHiltContainer<LoginFragment>(
            themeResId = R.style.Theme_ZimProfessionals
        ) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        //login with empty password, and empty field error is displayed in the password layout
        onView(withId(R.id.email_address)).perform(typeText(INVALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.btnLogin)).perform(click())

        //check error is displayed
        onView(withId(R.id.inputPassword)).check(
            matches(
                withErrorText(
                    appContext.resources.getString(
                        R.string.error_empty_field
                    )
                )
            )
        )
    }

    @Test
    fun loginWithInvalidEmail_displaysError() {
        launchFragmentInHiltContainer<LoginFragment>(
            themeResId = R.style.Theme_ZimProfessionals
        ) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        //login with invalid email and password displays invalid email error
        onView(withId(R.id.email_address)).perform(typeText(INVALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(typeText(INVALID_PASSWORD), closeSoftKeyboard())
        onView(withId(R.id.btnLogin)).perform(click())

        //check error is displayed
        onView(withId(R.id.inputEmailAddress)).check(
            matches(
                withErrorText(
                    appContext.resources.getString(
                        R.string.error_invalid_email
                    )
                )
            )
        )
    }

    @Test
    fun loginWithInvalidPassword_displaysError() {
        launchFragmentInHiltContainer<LoginFragment>(
            themeResId = R.style.Theme_ZimProfessionals
        ) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        //login with valid email and invalid password displays invalid password
        onView(withId(R.id.email_address)).perform(typeText(VALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(typeText(INVALID_PASSWORD), closeSoftKeyboard())
        onView(withId(R.id.btnLogin)).perform(click())

        //check error is displayed
        onView(withId(R.id.inputPassword)).check(
            matches(
                withErrorText(
                    appContext.resources.getString(
                        R.string.error_password_syntax
                    )
                )
            )
        )
    }

    @Test
    fun loginWithValidDetails_logsInUser() {
        var actualResult: AuthResponse? = null
        launchFragmentInHiltContainer<LoginFragment>(
            themeResId = R.style.Theme_ZimProfessionals
        ) {
            dataBindingIdlingResource.monitorFragment(this)

            parentFragmentManager.setFragmentResultListener(
                USER_RESPONSE,
                viewLifecycleOwner
            ) { USER_RESPONSE, bundle ->
                // Testing on Devices Lower than API 31 user this method or else no such method error is thrown
                actualResult = bundle.getParcelable(USER_RESPONSE)
            }
        }

        //login with valid email and invalid password displays invalid password
        onView(withId(R.id.email_address)).perform(typeText(VALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(typeText(VALID_PASSWORD), closeSoftKeyboard())
        onView(withId(R.id.btnLogin)).perform(click())

        //verify fragment sets the result
        assertThat(actualResult?.token, `is`(TEST_TOKEN))
        assertThat(actualResult?.expiration, `is`(TEST_EXPIRATION))
    }

}

const val INVALID_EMAIL = "test@test"
const val VALID_EMAIL = "testuser@testemail.com"
const val INVALID_PASSWORD = "password2"
const val VALID_PASSWORD = "Password123#"
