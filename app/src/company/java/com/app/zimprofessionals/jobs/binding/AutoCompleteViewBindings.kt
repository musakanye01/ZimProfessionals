package com.app.zimprofessionals.jobs.binding

import android.widget.ArrayAdapter
import androidx.annotation.ArrayRes
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R
import com.app.zimprofessionals.model.Currency.AUD
import com.app.zimprofessionals.model.Currency.USD
import com.app.zimprofessionals.model.ExperienceLevel.*
import com.app.zimprofessionals.model.JobType.*
import com.app.zimprofessionals.model.Status
import com.google.android.material.textfield.MaterialAutoCompleteTextView

@BindingAdapter("app:adapter")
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
fun setText(textView: MaterialAutoCompleteTextView, position: Int) {
    when (textView.id) {
        R.id.experienceLevel -> setExperienceLevel(textView, position)
        R.id.currency -> setCurrency(textView, position)
        R.id.jobStatus -> setJobStatus(textView, position)
        R.id.jobType -> setJobType(textView, position)
    }
}

private fun setJobType(textView: MaterialAutoCompleteTextView, position: Int) {
    val text: String

    with(textView.resources) {
        text = when (position) {
            FULL_TIME.ordinal -> {
                getString(R.string.title_full_time)
            }
            PROJECT.ordinal -> {
                getString(R.string.title_project)
            }
            CASUAL.ordinal -> {
                getString(R.string.title_casual)
            }
            PART_TIME.ordinal -> {
                getString(R.string.title_part_time)
            }
            else -> {
                getString(R.string.title_empty_string)
            }
        }
    }
    textView.setText(text, false)
}

private fun setJobStatus(textView: MaterialAutoCompleteTextView, position: Int) {
    val text: String
    with(textView.resources) {
        text = when (position) {
            Status.NOT_LISTED.ordinal -> {
                getString(R.string.title_not_listed)
            }
            Status.ACTIVE.ordinal -> {
                getString(R.string.title_active)
            }
            Status.ON_HOLD.ordinal -> {
                getString(R.string.title_on_hold)
            }
            Status.CLOSED.ordinal -> {
                getString(R.string.title_closed)
            }
            else -> {
                getString(R.string.title_empty_string)
            }
        }
    }
    textView.setText(text, false)
}

private fun setCurrency(textView: MaterialAutoCompleteTextView, position: Int) {
    val text: String

    with(textView.resources) {
        text = when (position) {
            USD.ordinal -> {
                getString(R.string.title_usd)
            }
            AUD.ordinal -> {
                getString(R.string.title_aud)
            }
            else -> {
                getString(R.string.title_empty_string)
            }
        }
    }
    textView.setText(text, false)
}

private fun setExperienceLevel(textView: MaterialAutoCompleteTextView, position: Int) {
    val text: String

    with(textView.resources) {
        text = when (position) {
            ENTRY_LEVEL.ordinal -> {
                getString(R.string.title_entry)
            }
            MID_LEVEL.ordinal -> {
                getString(R.string.title_mid)
            }
            MID_TO_SENIOR_LEVEL.ordinal -> {
                getString(R.string.title_mid_senior)
            }
            SENIOR_LEVEL.ordinal -> {
                getString(R.string.title_senior)
            }
            else -> {
                getString(R.string.title_empty_string)
            }
        }
    }
    textView.setText(text, false)
}
