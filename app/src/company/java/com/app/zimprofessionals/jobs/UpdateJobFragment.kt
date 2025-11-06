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
import androidx.navigation.fragment.navArgs
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentUpdateJobBinding
import com.app.zimprofessionals.ext.formatApplicationDeadline
import com.app.zimprofessionals.ext.formatSelection
import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.Skill
import com.app.zimprofessionals.model.UpdateJob
import com.google.android.material.datepicker.MaterialDatePicker
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UpdateJobFragment : BaseFragment<FragmentUpdateJobBinding>() {

    private val viewModel: UpdateJobFragmentViewModel by viewModels()
    private val args: UpdateJobFragmentArgs by navArgs()

    private var skills: List<Skill>? = null
    private var applicationDeadlineInstance: String? = null
    private var dateTime: String? = null

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentUpdateJobBinding =
        FragmentUpdateJobBinding.inflate(inflater, container, attachToRoot)

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.getJobDetails(args.jobId)
        showLoadingIndicator(true)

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
                val job = getUpdatedJobDetails()
                viewModel.updateJob(job)
            }
        }

        viewModel.jobUpdate.observe(viewLifecycleOwner) {
            findNavController().navigateUp()
        }

        viewModel.skills.observe(viewLifecycleOwner) {
            skills = it
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showSnackBar(errorMessage)
        }

        viewModel.jobResult.observe(viewLifecycleOwner) { job ->
            displayJobDetails(job)
        }
    }


    @RequiresApi(Build.VERSION_CODES.O)
    private fun displayJobDetails(item: Job) {
        showLoadingIndicator(false)

        with(binding) {
            applicationDeadlineInstance = item.formatApplicationDeadline()[1]
            val formattedDate = item.formatApplicationDeadline()[0]
            applicationDeadline.setText(formattedDate)

            item.skill1Name?.let { name -> skill1.setText(name, false) }
            item.skill2Name?.let { name -> skill2.setText(name, false) }

            dateTime = item.dateListed
            job = item
            skills = this@UpdateJobFragment.skills
            executePendingBindings()
        }
    }

    private fun getUpdatedJobDetails(): UpdateJob {
        return binding.run {
            UpdateJob(
                id = args.jobId,
                title = "${jobTitle.text}",
                description = "${jobDescription.text}",
                amount = "${amount.text}".toFloat(),
                dateListed = dateTime,
                skill1Id = getSkillId("${skill1.text}"),
                skill1Name = "${skill1.text}",
                skill2Id = getSkillId("${skill2.text}"),
                skill2Name = "${skill2.text}",
                currency = "${currency.text}",
                applicationDeadline = applicationDeadlineInstance,
                experienceLevel = experienceLevel.listSelection + 1,
                jobType = jobType.listSelection + 1,
                status = jobStatus.listSelection + 1,
            )
        }
    }

    private fun getSkillId(skillName: String): String? {
        val skill = skills?.find { it.name == skillName }
        return skill?.id
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}

private const val TAG = "CreateJobFragment"