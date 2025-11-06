package com.app.zimprofessionals.auth.utils

import com.app.zimprofessionals.databinding.FragmentLoginBinding
import com.app.zimprofessionals.ext.checkIfEmpty
import com.app.zimprofessionals.ext.isEmailValid
import com.app.zimprofessionals.ext.isPasswordValid
import com.app.zimprofessionals.model.Company

class LoginUtils : AuthUtils<FragmentLoginBinding> {

    private lateinit var binding: FragmentLoginBinding

    override fun registerTextWatcher() {
        with(binding) {
            inputEmailAddress.editText?.addTextChangedListener(onTextChangedListener)
            inputPassword.editText?.addTextChangedListener(onTextChangedListener)
        }
    }

    override fun clearError() {
        with(binding) {
            if (inputEmailAddress.isErrorEnabled && inputEmailAddress.error != null) {
                inputEmailAddress.error = null
            }
            if (inputPassword.isErrorEnabled && inputPassword.error != null) {
                inputPassword.error = null
            }
        }
    }

    override fun setBinding(binding: FragmentLoginBinding) {
        this.binding = binding
    }

    override fun getCompanyDetails(): Company {
        with(binding) {
            return Company(username = "${emailAddress.text}", password = "${password.text}")
        }
    }

    override fun validateInput(): Boolean {
        with(binding) {
            return !inputEmailAddress.checkIfEmpty()
                    || !inputPassword.checkIfEmpty()
                    || !inputEmailAddress.isEmailValid()
                    || !inputPassword.isPasswordValid()
        }
    }

    override fun unregisterTextWatcher() {
        with(binding) {
            inputEmailAddress.editText?.removeTextChangedListener(onTextChangedListener)
            inputPassword.editText?.removeTextChangedListener(onTextChangedListener)
        }
    }
}