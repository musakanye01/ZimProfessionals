package com.app.zimprofessionals.util

import android.view.View
import android.widget.ImageView
import androidx.annotation.IdRes
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import org.hamcrest.Matcher

object ChildViewAction {

    fun clickOnChildViewWithId(@IdRes id: Int) = object : ViewAction {
        override fun getDescription(): String {
            return "Click on itemView child with id: $id"
        }

        override fun getConstraints(): Matcher<View> {
            return isAssignableFrom(ImageView::class.java)
        }

        override fun perform(uiController: UiController?, view: View?) {
            val childView = view?.findViewById<View>(id)
            childView?.performClick()
        }
    }
}