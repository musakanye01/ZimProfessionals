package com.app.zimprofessionals.profile.bindings

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.app.zimprofessionals.R


@BindingAdapter("android:src")
fun setSrc(imageView: ImageView, liked: Boolean) {
    val imageDrawable = if (liked) {
        R.drawable.ic_thumbs_up_filled
    } else {
        R.drawable.ic_thumbs_up_outlined
    }

    imageView.setImageResource(imageDrawable)
}

