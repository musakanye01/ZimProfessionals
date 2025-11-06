package com.app.zimprofessionals.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.auth.utils.AuthUtils
import com.app.zimprofessionals.auth.utils.RegisterUtils
import com.app.zimprofessionals.databinding.FragmentRegisterBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(),
    AuthUtils<FragmentRegisterBinding> by RegisterUtils() {

    private val viewModel: RegisterFragmentViewModel by viewModels()

    override fun bindFragment(
        inflater: LayoutInflater, container: ViewGroup?, attachToRoot: Boolean
    ): FragmentRegisterBinding = FragmentRegisterBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setBinding(binding)
        registerTextWatcher()

        with(binding) {
            btnSignUp.setOnClickListener {
                if (validateInput()) return@setOnClickListener

                val user = getUserDetails()
                viewModel.signUp(user)
                showLoadingIndicator(true)
            }
        }

        viewModel.signUpResult.observe(viewLifecycleOwner) { authenticatedUser ->
            showLoadingIndicator(false)

            val bundle = Bundle().apply {
                putParcelable(USER_RESPONSE, authenticatedUser)
            }
            requireActivity().supportFragmentManager.setFragmentResult(USER_RESPONSE, bundle)
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showLoadingIndicator(false)
            showSnackBar(errorMessage)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterTextWatcher()
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        val activity = requireActivity()
        if (activity is RegisterActivity) {
            activity.showLoadingIndicator(isLoading)
        }
    }
}