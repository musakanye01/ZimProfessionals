package com.app.zimprofessionals.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.databinding.FragmentWelcomeBinding
import com.app.zimprofessionals.ext.navigate
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class WelcomeFragment : BaseFragment<FragmentWelcomeBinding>() {

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentWelcomeBinding = FragmentWelcomeBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnContinue.setOnClickListener {
            navigate(WelcomeFragmentDirections.toLoginTypeFragment())
        }
    }
}