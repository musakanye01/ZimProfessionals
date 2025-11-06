package com.app.zimprofessionals.jobs.binding

import android.widget.ArrayAdapter
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.model.Skill
import com.google.android.material.textfield.MaterialAutoCompleteTextView

@BindingAdapter("app:adapter")
fun setAdapter(autoCompleteTextView: MaterialAutoCompleteTextView, skills: List<Skill>) {
    val skillNames = skills.map { skill -> skill.name }
    val adapter =
        ArrayAdapter(autoCompleteTextView.context, android.R.layout.simple_list_item_1, skillNames)

    autoCompleteTextView.setAdapter(adapter)
}