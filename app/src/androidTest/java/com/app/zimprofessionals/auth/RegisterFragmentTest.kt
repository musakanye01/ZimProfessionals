package com.app.zimprofessionals.auth

import android.content.Context
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.assertThat
import androidx.test.espresso.matcher.ViewMatchers.withId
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
import org.hamcrest.CoreMatchers
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class RegisterFragmentTest {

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
    fun signUpWithEmptyFields_displaysError() {
        launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.btnSignUp)).perform(click())
        onView(withId(R.id.inputFirstName)).check(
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
    fun signUpWithFirstName_Only_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.btnSignUp)).perform(click())

        onView(withId(R.id.inputLastName)).check(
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
    fun signUpWithFirstName_LastName_Only_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.btnSignUp)).perform(click())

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
    fun signUpWithFirstName_LastName_Email_Only_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.emailAddress)).perform(typeText(INVALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.btnSignUp)).perform(click())

        onView(withId(R.id.inputUserPassword)).check(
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
    fun signUpWithFirstName_LastName_Email_Password_Only_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.emailAddress)).perform(typeText(INVALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(typeText(INVALID_PASSWORD), closeSoftKeyboard())
        onView(withId(R.id.btnSignUp)).perform(click())

        onView(withId(R.id.inputConfirmPassword)).check(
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
    fun signUpWithInvalidEmail_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.emailAddress)).perform(typeText(INVALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(typeText(INVALID_PASSWORD), closeSoftKeyboard())
        onView(withId(R.id.confirmPassword)).perform(
            typeText(INVALID_PASSWORD),
            closeSoftKeyboard()
        )
        onView(withId(R.id.btnSignUp)).perform(click())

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
    fun signUpWithInvalidPassword_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.emailAddress)).perform(typeText(VALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(typeText(INVALID_PASSWORD), closeSoftKeyboard())
        onView(withId(R.id.confirmPassword)).perform(
            typeText(INVALID_PASSWORD),
            closeSoftKeyboard()
        )
        onView(withId(R.id.btnSignUp)).perform(click())

        onView(withId(R.id.inputUserPassword)).check(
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
    fun signUpWith_Valid_and_NonValid_Password_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.emailAddress)).perform(typeText(VALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(typeText(INVALID_PASSWORD), closeSoftKeyboard())
        onView(withId(R.id.confirmPassword)).perform(
            typeText(VALID_PASSWORD),
            closeSoftKeyboard()
        )
        onView(withId(R.id.btnSignUp)).perform(click())

        onView(withId(R.id.inputUserPassword)).check(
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
    fun signUpWith_Non_Matching_Passwords_displaysError() {
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.emailAddress)).perform(typeText(VALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(
            typeText(NON_MATCHING_VALID_PASSWORD),
            closeSoftKeyboard()
        )
        onView(withId(R.id.confirmPassword)).perform(
            typeText(VALID_PASSWORD),
            closeSoftKeyboard()
        )
        onView(withId(R.id.btnSignUp)).perform(click())

        onView(withId(R.id.inputUserPassword)).check(
            matches(
                withErrorText(
                    appContext.resources.getString(
                        R.string.error_passwords_should_match
                    )
                )
            )
        )
    }

    @Test
    fun signUpWith_Valid_Details_logsIn_User() {
        var actualResult: AuthResponse? = null
         launchFragmentInHiltContainer<RegisterFragment>(themeResId = R.style.Theme_ZimProfessionals) {
            dataBindingIdlingResource.monitorFragment(this)

            parentFragmentManager.setFragmentResultListener(
                USER_RESPONSE,
                viewLifecycleOwner
            ) { USER_RESPONSE, bundle ->
                // Testing on Devices Lower than API 31 user this method or else no such method error is thrown
                actualResult = bundle.getParcelable(USER_RESPONSE)
            }
        }

        onView(withId(R.id.firstName)).perform(typeText(FIRST_NAME), closeSoftKeyboard())
        onView(withId(R.id.lastName)).perform(typeText(LAST_NAME), closeSoftKeyboard())
        onView(withId(R.id.emailAddress)).perform(typeText(VALID_EMAIL), closeSoftKeyboard())
        onView(withId(R.id.password)).perform(
            typeText(VALID_PASSWORD),
            closeSoftKeyboard()
        )
        onView(withId(R.id.confirmPassword)).perform(
            typeText(VALID_PASSWORD),
            closeSoftKeyboard()
        )
        onView(withId(R.id.btnSignUp)).perform(click())

        //verify fragment sets the result
        assertThat(actualResult?.token, CoreMatchers.`is`(TEST_TOKEN))
        assertThat(actualResult?.expiration, CoreMatchers.`is`(TEST_EXPIRATION))
    }
}

const val FIRST_NAME = "Test"
const val LAST_NAME = "User"
const val NON_MATCHING_VALID_PASSWORD = "Password123#@"