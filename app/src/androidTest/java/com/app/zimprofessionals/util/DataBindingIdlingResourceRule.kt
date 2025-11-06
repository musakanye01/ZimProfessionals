package com.app.zimprofessionals.util

import androidx.fragment.app.Fragment
import androidx.test.espresso.IdlingRegistry
import org.junit.rules.TestWatcher
import org.junit.runner.Description

class DataBindingIdlingResourceRule() : TestWatcher() {
    private val idlingResource = DataBindingIdlingResource()

    fun monitorFragment(fragment: Fragment) {
        idlingResource.monitorFragment(fragment)
    }

    override fun finished(description: Description) {
        IdlingRegistry.getInstance().unregister(idlingResource)
        super.finished(description)
    }

    override fun starting(description: Description) {
        IdlingRegistry.getInstance().register(idlingResource)
        super.starting(description)
    }

}