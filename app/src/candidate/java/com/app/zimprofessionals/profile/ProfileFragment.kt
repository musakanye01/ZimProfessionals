package com.app.zimprofessionals.profile

import android.graphics.drawable.AnimatedVectorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentProfileBinding
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.model.Profile
import com.bumptech.glide.Glide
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
        viewModel.userDetails.observe(viewLifecycleOwner) { profile ->
            showLoadingIndicator(false)
            displayUserDetails(profile)
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showLoadingIndicator(false)
            showSnackBar(errorMessage)
        }
    }

    private fun displayUserDetails(profileDetails: Profile) {
        with(binding) {
            Glide.with(requireContext())
                .asBitmap()
                .placeholder(getLoadingIndicator(userProfilePicture))
                .fallback(R.drawable.ic_placeholder_person)
                .load(profileDetails.profileImage?.url)
                .into(userProfilePicture)

            profile = profileDetails
            executePendingBindings()
        }
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}
// TODO: In version 1.2 add a feature to retry the request if loading fails
// TODO: Redesign the dashboard