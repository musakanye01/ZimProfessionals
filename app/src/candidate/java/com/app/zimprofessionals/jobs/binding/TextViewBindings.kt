package com.app.zimprofessionals.jobs.binding

import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R
import com.app.zimprofessionals.model.Currency.AUD
import com.app.zimprofessionals.model.Currency.USD
import com.app.zimprofessionals.model.JobType.*

@BindingAdapter("android:text")
fun setText(textView: TextView, position: Int) {
    when (textView.id) {
        R.id.currency -> setCurrency(textView, position)
        R.id.text_job_type -> setJobType(textView, position)
    }
}

private fun setJobType(textView: TextView, position: Int) {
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
    textView.text = text
}

private fun setCurrency(textView: TextView, position: Int) {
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
    textView.text = text
}
