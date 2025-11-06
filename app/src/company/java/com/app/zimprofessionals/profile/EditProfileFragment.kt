package com.app.zimprofessionals.profile

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.databinding.FragmentEditProfileBinding
import com.app.zimprofessionals.ext.checkSelfPermissionCompat
import com.app.zimprofessionals.ext.createTemporaryFileUri
import com.app.zimprofessionals.ext.shouldShowRequestPermissionRationaleCompat
import com.app.zimprofessionals.model.CompanyProfile
import com.app.zimprofessionals.model.ProfilePicture
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditProfileFragment : BaseFragment<FragmentEditProfileBinding>() {

    private val viewModel: EditProfileFragmentViewModel by viewModels()

    private var logoDetails: ProfilePicture? = null
    private var logoUri: Uri? = null

    private val takeImageResult =
        registerForActivityResult(TakePictureUriContract()) { (isSuccess, uri) ->
            if (isSuccess) {
                logoUri = uri
                viewModel.createFileFromUri(requireContext(), uri)
            }
        }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            val uri = requireActivity().createTemporaryFileUri()
            takeImageResult.launch(uri)
        } else {
            val errorMessage = "Error Requesting Camera permission"
            showSnackBar(errorMessage)
        }
    }

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentEditProfileBinding =
        FragmentEditProfileBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showLoadingIndicator(true)
        binding.iconNavigateUp.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.companyLogo.setOnClickListener {
            getImage()
        }

        binding.btnUpdateProfile.setOnClickListener {
            val profile = CompanyProfile(
                name = "${binding.companyName.text}",
                industry = "${binding.industry.text}",
                email = "${binding.emailAddress.text}",
                country = "${binding.country.text}",
                city = "${binding.city.text}",
                telephone = "${binding.telephone.text}",
                address = "${binding.address.text}",
                about = "${binding.aboutUs.text}",
                logo = logoDetails
            )
            viewModel.updateProfile(profile)
        }

        viewModel.imageFile.observe(viewLifecycleOwner) {
            viewModel.updateProfilePicture(it)
        }

        viewModel.profileDetails.observe(viewLifecycleOwner) {
            showLoadingIndicator(false)
            displayProfileDetails(it)
        }

        viewModel.profileImageUpdate.observe(viewLifecycleOwner) {
            if (it.url != null) {
                logoDetails = it
                binding.companyLogo.setImageURI(logoUri)
            }
        }

        viewModel.updateSuccess.observe(viewLifecycleOwner) {
            showSnackBar(it)
            findNavController().navigateUp()
        }
    }

    private fun getImage() {
        if (checkSelfPermissionCompat(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            val uri = requireActivity().createTemporaryFileUri()
            takeImageResult.launch(uri)
        } else {
            requestStoragePermission()
        }
    }

    private fun requestStoragePermission() {
        if (shouldShowRequestPermissionRationaleCompat(Manifest.permission.CAMERA)) {
            // show rationale first
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun displayProfileDetails(profileDetails: CompanyProfile) {
        with(binding) {
            logoDetails = profileDetails.logo
            profile = profileDetails
            executePendingBindings()
        }
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}