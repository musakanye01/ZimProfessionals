package com.app.zimprofessionals.util

import android.view.View
import androidx.test.espresso.matcher.BoundedMatcher
import com.google.android.material.textfield.TextInputLayout
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.Description
import org.hamcrest.Matcher


object ErrorMatcher {
    fun withErrorText(stringResource: String): Matcher<View> {
        return withError(`is`(stringResource))
    }

    private fun withError(stringMatcher: Matcher<String>) =
        object : BoundedMatcher<View, TextInputLayout>(TextInputLayout::class.java) {
            override fun describeTo(description: Description?) {
                description?.appendText("with Error:")
                stringMatcher.describeTo(description)

            }

            override fun matchesSafely(item: TextInputLayout?): Boolean {
                checkNotNull(item)
                val error = item.error
                return !error.isNullOrEmpty() && stringMatcher.matches(error)
            }
        }

}

