package com.app.zimprofessionals.auth.utils

import android.text.Editable
import android.text.TextWatcher
import androidx.viewbinding.ViewBinding
import com.app.zimprofessionals.model.Company

interface AuthUtils<V : ViewBinding> {
    val onTextChangedListener: TextWatcher
        get() = object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}

            override fun onTextChanged(text: CharSequence?, start: Int, before: Int, count: Int) {
                if (start != 0) clearError()
            }

            override fun afterTextChanged(p0: Editable?) {}
        }

    fun getCompanyDetails(): Company
    fun setBinding(binding: V)
    fun registerTextWatcher()
    fun unregisterTextWatcher()
    fun validateInput(): Boolean
    fun clearError()
}

