package com.app.zimprofessionals.util

import android.view.View
import androidx.annotation.StringRes
import androidx.test.espresso.matcher.ViewMatchers.*
import com.google.android.material.internal.BaselineLayout
import com.google.android.material.textview.MaterialTextView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matcher

fun bottomNavItemMatcher(@StringRes stringResource: Int): Matcher<View> = allOf(
    isAssignableFrom(MaterialTextView::class.java),
    withParent(isAssignableFrom(BaselineLayout::class.java)),
    withText(stringResource),
    withId(com.google.android.material.R.id.navigation_bar_item_small_label_view)
)
