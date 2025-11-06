package com.app.zimprofessionals.jobs.binding

import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R
import com.google.android.material.button.MaterialButton

@BindingAdapter("android:text")
fun setText(button: MaterialButton, applicantsNumber: Int) {
    val applicants = button.resources.run {
        if (applicantsNumber == 1) {
            getString(R.string.title_applicant)
        } else {
            getString(R.string.title_applicants)
        }
    }
    button.text = String.format("%d %s", applicantsNumber, applicants)
}

