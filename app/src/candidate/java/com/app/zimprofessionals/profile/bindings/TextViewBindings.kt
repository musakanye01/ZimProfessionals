package com.app.zimprofessionals.profile.bindings

import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R
import com.app.zimprofessionals.model.ExperienceLevel
import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.Profile
import java.util.*

@BindingAdapter("name")
fun setText(textView: TextView, profile: Profile?) {
    textView.text = String.format("%s %s", profile?.firstName, profile?.lastName)
}

@BindingAdapter("currency")
fun setCurrency(textView: TextView, profile: Profile?) {
    textView.text = String.format("%s %d/hour", profile?.currency, profile?.hourlyRate)
}

@BindingAdapter("amount")
fun setAmount(textView: TextView, job: Job?) {
    textView.text =
        String.format(Locale.getDefault(), "%s %.2f", job?.currency, job?.amount)
}

@BindingAdapter("professionLevel")
fun setProfessionLevel(textView: TextView, level: Int) {
    val text: String

    with(textView.resources) {
        text = when (level) {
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
    textView.text = text
}

@BindingAdapter("location")
fun setLocation(textView: TextView, job: Job) {

}