package com.app.zimprofessionals.auth.utils

import com.app.zimprofessionals.databinding.FragmentRegisterBinding
import com.app.zimprofessionals.ext.checkIfEmpty
import com.app.zimprofessionals.ext.doPasswordsMatch
import com.app.zimprofessionals.ext.isEmailValid
import com.app.zimprofessionals.ext.isPasswordValid
import com.app.zimprofessionals.model.User

class RegisterUtils : AuthUtils<FragmentRegisterBinding> {

    private lateinit var binding: FragmentRegisterBinding

    override fun clearError() {
        with(binding) {
            if (inputEmailAddress.isErrorEnabled && inputEmailAddress.error != null) {
                inputEmailAddress.error = null
            }
            if (inputUserPassword.isErrorEnabled && inputUserPassword.error != null) {
                inputUserPassword.error = null
            }
            if (inputFirstName.isErrorEnabled && inputFirstName.error != null) {
                inputFirstName.error = null
            }
            if (inputLastName.isErrorEnabled && inputLastName.error != null) {
                inputLastName.error = null
            }
            if (inputConfirmPassword.isErrorEnabled && inputConfirmPassword.error != null) {
                inputConfirmPassword.error = null
            }
        }
    }

    override fun setBinding(binding: FragmentRegisterBinding) {
        this.binding = binding
    }

    override fun registerTextWatcher() {
        with(binding) {
            inputFirstName.editText?.addTextChangedListener(onTextChangedListener)
            inputLastName.editText?.addTextChangedListener(onTextChangedListener)
            inputEmailAddress.editText?.addTextChangedListener(onTextChangedListener)
            inputUserPassword.editText?.addTextChangedListener(onTextChangedListener)
            inputConfirmPassword.editText?.addTextChangedListener(onTextChangedListener)
        }
    }

    override fun getUserDetails(): User {
        with(binding) {
            return User(
                firstName = "${firstName.text}",
                lastName = "${lastName.text}",
                email = "${emailAddress.text}",
                password = "${password.text}",
                confirmPassword = "${confirmPassword.text}"
            )
        }
    }

    override fun validateInput(): Boolean {
        with(binding) {
            return !inputFirstName.checkIfEmpty()
                    || !inputLastName.checkIfEmpty()
                    || !inputEmailAddress.checkIfEmpty()
                    || !inputUserPassword.checkIfEmpty()
                    || !inputConfirmPassword.checkIfEmpty()
                    || !inputEmailAddress.isEmailValid()
                    || !inputUserPassword.isPasswordValid()
                    || !inputConfirmPassword.isPasswordValid()
                    || !inputUserPassword.doPasswordsMatch(inputConfirmPassword)
        }
    }

    override fun unregisterTextWatcher() {
        with(binding) {
            inputFirstName.editText?.removeTextChangedListener(onTextChangedListener)
            inputLastName.editText?.removeTextChangedListener(onTextChangedListener)
            inputEmailAddress.editText?.removeTextChangedListener(onTextChangedListener)
            inputUserPassword.editText?.removeTextChangedListener(onTextChangedListener)
            inputConfirmPassword.editText?.removeTextChangedListener(onTextChangedListener)
        }
    }
}