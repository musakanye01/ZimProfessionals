package com.app.zimprofessionals.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.auth.utils.AuthUtils
import com.app.zimprofessionals.auth.utils.LoginUtils
import com.app.zimprofessionals.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : BaseFragment<FragmentLoginBinding>(),
    AuthUtils<FragmentLoginBinding> by LoginUtils() {

    private val viewModel: LoginFragmentViewModel by viewModels()

    override fun bindFragment(
        inflater: LayoutInflater, container: ViewGroup?, attachToRoot: Boolean
    ): FragmentLoginBinding = FragmentLoginBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setBinding(binding)
        registerTextWatcher()

        with(binding) {
            btnLogin.setOnClickListener {
                if (validateInput()) return@setOnClickListener

                val company = getCompanyDetails()
                viewModel.login(company)
                showLoadingIndicator(true)
            }
        }

        viewModel.loginResult.observe(viewLifecycleOwner) { authenticatedUser ->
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
        (requireActivity() as LoginActivity).showLoadingIndicator(isLoading)
    }
}