package com.app.zimprofessionals.profile.bindings

import android.widget.ArrayAdapter
import androidx.annotation.ArrayRes
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R
import com.app.zimprofessionals.model.ExperienceLevel
import com.app.zimprofessionals.model.Profession
import com.app.zimprofessionals.model.Skill
import com.google.android.material.textfield.MaterialAutoCompleteTextView

@BindingAdapter("adapter")
fun setAdapter(textView: MaterialAutoCompleteTextView, @ArrayRes resId: Int) {
    val adapter = textView.run {
        ArrayAdapter(
            context,
            android.R.layout.simple_list_item_1,
            resources.getStringArray(resId)
        )
    }
    textView.setAdapter(adapter)
}

@BindingAdapter("android:text")
fun setText(autoCompleteTextView: MaterialAutoCompleteTextView, text: String?) {
    autoCompleteTextView.setText(text, false)
}

@BindingAdapter("android:text")
fun setText(autoCompleteTextView: MaterialAutoCompleteTextView, position: Int) {
    val text: String

    with(autoCompleteTextView.resources) {
        text = when (position) {
            ExperienceLevel.Entry.ordinal -> {
                getString(R.string.title_entry)
            }
            ExperienceLevel.Mid.ordinal -> {
                getString(R.string.title_mid)
            }
            ExperienceLevel.MidToSenior.ordinal -> {
                getString(R.string.title_mid_senior)
            }
            ExperienceLevel.Senior.ordinal -> {
                getString(R.string.title_senior)
            }
            else -> {
                getString(R.string.title_empty_string)
            }
        }
    }
    autoCompleteTextView.setText(text, false)
}

@BindingAdapter("skillAdapter")
fun setSkillAdapter(autoCompleteTextView: MaterialAutoCompleteTextView, skills: List<Skill>?) {
    val skillNames = skills?.map { it.name }
    skillNames?.let {
        val adapter =
            ArrayAdapter(autoCompleteTextView.context, android.R.layout.simple_list_item_1, it)
        autoCompleteTextView.setAdapter(adapter)
    }
}

@BindingAdapter("professionAdapter")
fun setProfessionAdapter(
    autoCompleteTextView: MaterialAutoCompleteTextView,
    professions: List<Profession>?
) {
    val professionNames = professions?.map { it.name }
    professionNames?.let {
        val adapter =
            ArrayAdapter(
                autoCompleteTextView.context,
                android.R.layout.simple_list_item_1,
                it
            )

        autoCompleteTextView.setAdapter(adapter)
    }
}
