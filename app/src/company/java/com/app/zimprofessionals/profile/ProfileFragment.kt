package com.app.zimprofessionals.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.databinding.FragmentProfileBinding
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.model.CompanyProfile
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : BaseFragment<FragmentProfileBinding>() {

    private val viewModel: ProfileFragmentViewModel by viewModels()

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentProfileBinding = FragmentProfileBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showLoadingIndicator(true)
        viewModel.getProfile()

        binding.iconEditProfile.setOnClickListener {
            navigate(ProfileFragmentDirections.toEditProfileFragment())
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showLoadingIndicator(false)
            showSnackBar(errorMessage)
        }

        viewModel.profileDetails.observe(viewLifecycleOwner) {
            showLoadingIndicator(false)
            displayProfileDetails(it)
        }
    }

    private fun displayProfileDetails(profileDetails: CompanyProfile) {
        with(binding) {
            itemLoadingIndicator.visibility = View.VISIBLE
            profile = profileDetails
            executePendingBindings()

            if (!hasPendingBindings()) itemLoadingIndicator.visibility = View.GONE
        }
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}

