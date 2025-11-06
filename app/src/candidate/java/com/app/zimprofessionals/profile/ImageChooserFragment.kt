package com.app.zimprofessionals.profile

import android.Manifest.permission.CAMERA
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentImageChooserBinding
import com.app.zimprofessionals.ext.checkSelfPermissionCompat
import com.app.zimprofessionals.ext.createTemporaryFileUri
import com.app.zimprofessionals.ext.shouldShowRequestPermissionRationaleCompat
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.snackbar.Snackbar

class ImageChooserFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentImageChooserBinding? = null
    private val binding: FragmentImageChooserBinding get() = _binding!!

    private lateinit var profileUri: Uri

    private val getImageFromGallery =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                profileUri = uri
                val bundle = Bundle().apply {
                    putString(PROFILE_IMAGE_URI, profileUri.toString())
                }
                parentFragmentManager.setFragmentResult(PROFILE_IMAGE_URI, bundle)
            }
            dismiss()
        }

    private val takeImageResult =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                val bundle = Bundle().apply {
                    putString(PROFILE_IMAGE_URI, profileUri.toString())
                }
                parentFragmentManager.setFragmentResult(PROFILE_IMAGE_URI, bundle)
            } else {
                showSnackBar(getString(R.string.error_updating_profile_image))
            }
            dismiss()
        }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            takeImageResult.launch(profileUri)
        } else {
            val errorMessage = getString(R.string.error_camera_permission)
            showSnackBar(errorMessage)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        profileUri = if (savedInstanceState == null) {
            requireActivity().createTemporaryFileUri()
        } else {
            val uriString = savedInstanceState.getString(PROFILE_IMAGE_URI)
            Uri.parse(uriString)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentImageChooserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.openCamera.setOnClickListener {
            getImageFromCamera()
        }

        binding.openGallery.setOnClickListener {
            getImageFromGallery.launch(GALLERY_MIME_TYPE)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(PROFILE_IMAGE_URI, profileUri.toString())
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    private fun getImageFromCamera() {
        if (checkSelfPermissionCompat(CAMERA) == PackageManager.PERMISSION_GRANTED) {
            takeImageResult.launch(profileUri)
        } else {
            requestCameraPermission()
        }
    }

    private fun requestCameraPermission() {
        if (shouldShowRequestPermissionRationaleCompat(CAMERA)) {
            // show rationale first
            requestPermissionLauncher.launch(CAMERA)
        } else {
            requestPermissionLauncher.launch(CAMERA)
        }
    }

    private fun showSnackBar(message: String) {
        Snackbar.make(
            requireView(),
            message,
            Snackbar.LENGTH_LONG
        ).show()
    }

}

private const val GALLERY_MIME_TYPE = "image/*"