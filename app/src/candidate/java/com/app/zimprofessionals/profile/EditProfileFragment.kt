package com.app.zimprofessionals.profile

import android.net.Uri
import android.os.Bundle
import android.view.*
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentEditProfileBinding
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.model.Profession
import com.app.zimprofessionals.model.Profile
import com.app.zimprofessionals.model.ProfilePicture
import com.app.zimprofessionals.model.Skill
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class EditProfileFragment : BaseFragment<FragmentEditProfileBinding>() {

    private val viewModel: EditProfileFragmentViewModel by viewModels()

    private lateinit var profileUri: Uri

    private var profilePictureDetails: ProfilePicture? = null
    private var skills: List<Skill>? = null
    private var professions: List<Profession>? = null

    private var professionLevel: Int = -1

    override fun bindFragment(
        inflater: LayoutInflater, container: ViewGroup?, attachToRoot: Boolean
    ): FragmentEditProfileBinding =
        FragmentEditProfileBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        parentFragmentManager.setFragmentResultListener(
            PROFILE_IMAGE_URI,
            viewLifecycleOwner
        ) { _, bundle ->

            val uriString = bundle.getString(PROFILE_IMAGE_URI)
            profileUri = Uri.parse(uriString)
            getLoadingIndicator(binding.userAvatar)

            viewModel.createScaledBitmap(
                binding.userAvatar.width,
                binding.userAvatar.height,
                profileUri,
                requireContext()
            )
        }

        addMenu()
        showLoadingIndicator(true)
        viewModel.getProfile()

        with(binding) {
            userAvatar.setOnClickListener {
                navigate(EditProfileFragmentDirections.toImageChooserFragment())
            }
            btnDeleteAccount.setOnClickListener {
                navigate(EditProfileFragmentDirections.toDeleteAccountFragment())
            }
        }

        viewModel.professions.observe(viewLifecycleOwner) {
            professions = it
        }

        viewModel.skills.observe(viewLifecycleOwner) {
            skills = it
        }

        viewModel.userDetails.observe(viewLifecycleOwner) {
            showLoadingIndicator(false)
            displayUserDetails(it)
        }

        viewModel.profileBitmap.observe(viewLifecycleOwner) {
            binding.userAvatar.setImageBitmap(it)
        }

        viewModel.profileImageUpdate.observe(viewLifecycleOwner) {
            if (it.url != null) {
                profilePictureDetails = it
            }
        }

        viewModel.updateSuccess.observe(viewLifecycleOwner) {
            findNavController().navigateUp()
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showLoadingIndicator(false)
            showSnackBar(errorMessage)
        }

        binding.professionLevel.setOnItemClickListener { _, _, position, _ ->
            professionLevel = position + 1
        }
    }

    private fun getUpdatedProfileDetails(): Profile {
        with(binding) {
            return Profile(
                firstName = "${firstName.text}",
                lastName = "${lastName.text}",
                email = "${emailAddress.text}",
                profileImage = profilePictureDetails,
                skill1Id = getSkillId("${skill1.text}"),
                skill1Name = "${skill1.text}",
                skill2Id = getSkillId("${skill2.text}"),
                skill2Name = "${skill2.text}",
                skill3Id = getSkillId("${skill3.text}"),
                skill3Name = "${skill3.text}",
                aboutMe = "${professionalSummary.text}",
                professionExperienceLevel = this@EditProfileFragment.professionLevel,
                professionId = getProfessionId("${professions.text}"),
                professionName = "${professions.text}",
                currency = "${currency.text}",
                hourlyRate = "${hourlyRate.text}".toInt()
            )
        }
    }

    private fun getSkillId(skillName: String): String? {
        val skill = skills?.find { it.name == skillName }
        return skill?.id
    }

    private fun getProfessionId(professionName: String): String? {
        val profession = professions?.find { it.name == professionName }
        return profession?.id
    }

    private fun displayUserDetails(profileDetails: Profile) {
        if (profileDetails.professionExperienceLevel > 0) professionLevel =
            profileDetails.professionExperienceLevel

        profilePictureDetails = profileDetails.profileImage
        with(binding) {

            Glide.with(requireContext())
                .asBitmap()
                .placeholder(getLoadingIndicator(userAvatar))
                .fallback(R.drawable.ic_placeholder_person)
                .load(profileDetails.profileImage?.url)
                .into(userAvatar)

            profession = this@EditProfileFragment.professions
            skill = this@EditProfileFragment.skills
            profile = profileDetails

            executePendingBindings()
        }
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }

    private fun addMenu() {
        val menuHost: MenuHost = requireActivity()

        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_save_profile, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                if (menuItem.itemId == R.id.save) {
                    val profile = getUpdatedProfileDetails()
                    viewModel.updateUserDetails(profile)
                    return true
                }
                return false
            }

        }, viewLifecycleOwner)
    }
}

const val PROFILE_IMAGE_URI = "PROFILE_IMAGE_URI"
// TODO: input chips like gmail in later versions
// TODO: Use Text Creators as per the DataBinding lessons learnt article. Remove custom adapters

