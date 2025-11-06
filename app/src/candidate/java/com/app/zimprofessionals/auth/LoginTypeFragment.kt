package com.app.zimprofessionals.auth

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.databinding.FragmentLoginTypeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginTypeFragment : BaseFragment<FragmentLoginTypeBinding>() {

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentLoginTypeBinding =
        FragmentLoginTypeBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        with(binding) {
            btnLogin.setOnClickListener { view ->
                view.alpha = 1.0f
                btnRegister.alpha = 0.5f
                startActivity(Intent(requireActivity(), LoginActivity::class.java))
            }

            btnRegister.setOnClickListener { view ->
                view.alpha = 1.0f
                btnLogin.alpha = 0.5f
                startActivity(Intent(requireActivity(), RegisterActivity::class.java))
            }
        }
    }
}