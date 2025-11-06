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

        binding.btnSignUp.setOnClickListener {
            if (validateInput()) return@setOnClickListener

            val company = getCompanyDetails()
            viewModel.signUp(company)
            showLoadingIndicator(true)
        }


        viewModel.signUpResult.observe(viewLifecycleOwner) { authenticatedUser ->
            showLoadingIndicator(false)

            val bundle = Bundle().apply {
                putParcelable(AUTH_RESPONSE, authenticatedUser)
            }
            requireActivity().supportFragmentManager.setFragmentResult(AUTH_RESPONSE, bundle)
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
        (requireActivity() as RegisterActivity).showLoadingIndicator(isLoading)
    }
}

// TODO: Move ext package to main source set
// TODO: The login flow is shared but in a complex way.Is there a way to centralize it ?