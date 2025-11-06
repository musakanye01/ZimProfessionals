package com.app.zimprofessionals.jobs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentJobBinding
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.model.DeleteJob
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class JobFragment : BaseFragment<FragmentJobBinding>() {

    private val viewModel: JobFragmentViewModel by viewModels()
    private val adapter = JobAdapter { viewId, job ->
        when (viewId) {
            R.id.card_job -> navigate(JobFragmentDirections.toUpdateJobFragment(job.id))
            R.id.icon_delete_job -> {
                val jobItem = DeleteJob(job.id, "")
                viewModel.deleteJob(jobItem)
            }
            R.id.btn_applicants -> navigate(
                JobFragmentDirections.toApplicantsFragment(
                    job.id,
                    job.title
                )
            )
        }
    }

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentJobBinding = FragmentJobBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showLoadingIndicator(true)
        viewModel.getJobs()

        binding.listPostedJobs.adapter = adapter

        viewModel.jobs.observe(viewLifecycleOwner) {
            showLoadingIndicator(false)
            adapter.submitList(it)
        }
        viewModel.deleteJob.observe(viewLifecycleOwner) {
            viewModel.getJobs()
        }
        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showSnackBar(errorMessage)
        }
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}