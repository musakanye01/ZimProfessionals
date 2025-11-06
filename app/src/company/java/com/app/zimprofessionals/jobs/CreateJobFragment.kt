package com.app.zimprofessionals.jobs

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.annotation.RequiresApi
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentCreateJobBinding
import com.app.zimprofessionals.ext.formatSelection
import com.app.zimprofessionals.model.AddJob
import com.app.zimprofessionals.model.Skill
import com.google.android.material.datepicker.MaterialDatePicker
import dagger.hilt.android.AndroidEntryPoint
import java.time.LocalDateTime

@AndroidEntryPoint
class CreateJobFragment : BaseFragment<FragmentCreateJobBinding>() {

    private val viewModel: CreateJobFragmentViewModel by viewModels()

    private var skills: List<Skill>? = null
    private var applicationDeadlineInstance: String? = null
    private var dateTime: String? = null

    override fun bindFragment(
        inflater: LayoutInflater, container: ViewGroup?, attachToRoot: Boolean
    ): FragmentCreateJobBinding =
        FragmentCreateJobBinding.inflate(inflater, container, attachToRoot)

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.getSkills()

        with(binding) {
            applicationDeadline.setOnFocusChangeListener { _, isFocused ->
                if (isFocused) {
                    val datePicker =
                        MaterialDatePicker.Builder.datePicker()
                            .setTitleText(getString(R.string.title_select_date)).build()

                    datePicker.show(childFragmentManager, TAG)
                    datePicker.addOnDismissListener {
                        applicationDeadlineInstance = datePicker.formatSelection()[1]
                        val formattedDate = datePicker.formatSelection()[0]
                        applicationDeadline.setText(formattedDate)
                    }
                }
            }

            btnPostJob.setOnClickListener {
                val job = getNewJobDetails()
                viewModel.postJob(job)
            }

            iconNavigateUp.setOnClickListener {
                findNavController().navigateUp()
            }
        }

        viewModel.skills.observe(viewLifecycleOwner) {
            skills = it

            val skillNames = it.map { skill -> skill.name }
            val skillAdapter =
                ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, skillNames)

            with(binding) {
                skill1.setAdapter(skillAdapter)
                skill2.setAdapter(skillAdapter)
            }
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showSnackBar(errorMessage)
        }

        viewModel.jobResult.observe(viewLifecycleOwner) {
            findNavController().navigateUp()
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun getNewJobDetails(): AddJob {
        dateTime = "${LocalDateTime.now()}"

        return binding.run {
            AddJob(
                title = "${jobTitle.text}",
                description = "${jobDescription.text}",
                currency = "${currency.text}",
                skill1Name = "${skill1.text}",
                skill2Name = "${skill2.text}",
                amount = "${amount.text}".toFloat(),
                dateListed = dateTime,
                applicationDeadline = applicationDeadlineInstance,
                experienceLevel = experienceLevel.listSelection + 1,
                jobType = jobType.listSelection + 1,
                status = jobStatus.listSelection + 1,
                skill1Id = getSkillId("${skill1.text}"),
                skill2Id = getSkillId("${skill2.text}")
            )
        }
    }

    private fun getSkillId(skillName: String): String? {
        val skill = skills?.find { it.name == skillName }
        return skill?.id
    }
}

private const val TAG = "CreateJobFragment"

// TODO: Fix time zones especially when viewing when an applicant applied
