package com.app.zimprofessionals.profile.bindings

import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.model.CompanyProfile
import com.bumptech.glide.Glide
import com.google.android.material.imageview.ShapeableImageView

@BindingAdapter("app:logoUrl")
fun setLogoUrl(imageView: ShapeableImageView, logoUrl: String) {
    Glide.with(imageView.context)
        .load(logoUrl)
        .centerCrop()
        .into(imageView)
}

@BindingAdapter("android:text")
fun setText(textView: TextView, profile: CompanyProfile) {
    textView.text = String.format("%s , %s", profile.city, profile.country)
}