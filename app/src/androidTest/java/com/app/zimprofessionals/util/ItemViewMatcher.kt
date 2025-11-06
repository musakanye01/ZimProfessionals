package com.app.zimprofessionals.util

import android.view.View
import android.widget.TextView
import androidx.annotation.IdRes
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.matcher.BoundedMatcher
import com.app.zimprofessionals.R
import com.app.zimprofessionals.jobs.JobAdapter
import org.hamcrest.Description
import org.hamcrest.Matcher

object ItemViewMatcher {

    fun withId(@IdRes int: Int): Matcher<in RecyclerView.ViewHolder> {
        return withItemId(int)
    }

    private fun withItemId(idMatcher: Int) = object :
        BoundedMatcher<RecyclerView.ViewHolder, JobAdapter.ViewHolder>(JobAdapter.ViewHolder::class.java) {

        override fun describeTo(description: Description?) {
            description?.appendText("with view id:")
        }

        override fun matchesSafely(item: JobAdapter.ViewHolder?): Boolean {
            checkNotNull(item)
            val view = item.itemView.findViewById<View>(idMatcher)

            return idMatcher == view.id
        }
    }

    fun withText(text: String): Matcher<in RecyclerView.ViewHolder> {
        return withItemText(text)
    }

    private fun withItemText(matchedText: String) = object :
        BoundedMatcher<RecyclerView.ViewHolder, JobAdapter.ViewHolder>(JobAdapter.ViewHolder::class.java) {
        override fun describeTo(description: Description?) {
            description?.appendText("with item text: ")
        }

        override fun matchesSafely(item: JobAdapter.ViewHolder?): Boolean {
            checkNotNull(item)
            val view = item.itemView.findViewById<View>(R.id.text_job_title)

            return view is TextView && view.text == matchedText
        }
    }
}