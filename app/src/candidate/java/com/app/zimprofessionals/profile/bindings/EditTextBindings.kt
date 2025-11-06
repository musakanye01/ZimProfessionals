package com.app.zimprofessionals.profile.bindings

import androidx.databinding.BindingAdapter
import com.google.android.material.textfield.TextInputEditText

@BindingAdapter("hourlyRate")
fun setHourlyRate(editText: TextInputEditText, amount: Int) {
    editText.setText(amount.toString())
}