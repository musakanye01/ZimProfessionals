package com.app.zimprofessionals.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.databinding.FragmentUserTypeBinding
import com.app.zimprofessionals.ext.navigate
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UserTypeFragment : BaseFragment<FragmentUserTypeBinding>() {

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentUserTypeBinding = FragmentUserTypeBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCompany.setOnClickListener {
            navigate(UserTypeFragmentDirections.toLoginTypeFragment())
        }
    }
}