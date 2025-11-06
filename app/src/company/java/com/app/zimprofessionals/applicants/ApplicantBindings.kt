package com.app.zimprofessionals.applicants

import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.model.Applicant

@BindingAdapter("android:text")
fun setText(textView: TextView, item: Applicant) {
    textView.text = String.format("%s %s", item.firstName, item.lastName)
}