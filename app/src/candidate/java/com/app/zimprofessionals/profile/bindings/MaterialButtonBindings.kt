package com.app.zimprofessionals.profile.bindings

import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R
import com.app.zimprofessionals.model.Job
import com.google.android.material.button.MaterialButton

@BindingAdapter("android:text")
fun setText(button: MaterialButton, item: Job?){
    if (item?.applicationId != null) {
        button.setText(R.string.title_applied)
        button.isEnabled = false
    } else {
        button.setText(R.string.action_apply)
        button.isEnabled = true
    }
}