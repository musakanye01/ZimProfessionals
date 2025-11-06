package com.app.zimprofessionals.util

import android.view.View
import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.test.espresso.matcher.BoundedMatcher
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.Description
import org.hamcrest.Matcher

object HasDrawableMatcher {

    fun hasDrawable(@DrawableRes resId: Int): Matcher<View> {
        return hasDrawable(`is`(resId))
    }

    private fun hasDrawable(drawable: Matcher<Int>) =
        object : BoundedMatcher<View, ImageView>(ImageView::class.java) {
            override fun describeTo(description: Description?) {
                description?.appendText("has Drawable:")
                drawable.describeTo(description)
            }

            override fun matchesSafely(item: ImageView?): Boolean {
                checkNotNull(item)
                val currentDrawable = item.drawable

                return !drawable.matches(currentDrawable)
            }
        }
}
