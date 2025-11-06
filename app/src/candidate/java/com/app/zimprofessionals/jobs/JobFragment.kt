package com.app.zimprofessionals.jobs

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentJobBinding
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.model.JobFilterType
import com.app.zimprofessionals.model.Like
import com.app.zimprofessionals.model.Unlike
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class JobFragment : BaseFragment<FragmentJobBinding>(), AdapterView.OnItemSelectedListener {

    private val viewModel: JobFragmentViewModel by viewModels()

    private var itemPosition: Int = -1
    private val adapter = JobAdapter { viewId, job, adapterPosition ->
        when (viewId) {
            R.id.card_job -> navigate(JobFragmentDirections.toJobDetailFragment(job.id))
            R.id.icon_like_job -> {
                itemPosition = adapterPosition
                if (job.liked) {
                    viewModel.unlikeJob(Unlike(job.id))
                } else {
                    viewModel.likeJob(Like(job.id))
                }
            }
            R.id.btn_apply -> {
                navigate(JobFragmentDirections.toApplyFragment(job.id))
            }
        }
    }

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentJobBinding = FragmentJobBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        populateSpinner()
        binding.listJobs.adapter = adapter

        viewModel.jobs.observe(viewLifecycleOwner) {
            showLoadingIndicator(false)
            adapter.submitList(it)
        }

        viewModel.likeJob.observe(viewLifecycleOwner) {
            viewModel.getJobs()
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { _ ->
            showLoadingIndicator(false)
//            showSnackBar(errorMessage)
        }

        viewModel.likeErrorResult.observe(viewLifecycleOwner) {
            adapter.notifyItemChanged(itemPosition)
            showSnackBar(getString(R.string.error_liking_job))
        }
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        showLoadingIndicator(true)
        when (position) {
            0 -> viewModel.setFiltering(JobFilterType.ALL_JOBS)
            1 -> viewModel.setFiltering(JobFilterType.LIKED_JOBS)
        }
    }

    override fun onNothingSelected(p0: AdapterView<*>?) {
    }

    private fun populateSpinner() {
        ArrayAdapter.createFromResource(
            requireContext(),
            R.array.filter_options,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.filterJobsSpinner.adapter = adapter
            binding.filterJobsSpinner.setSelection(0)
        }

        binding.filterJobsSpinner.onItemSelectedListener = this
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}

// TODO: Handle cancellation of subsequent requests and only process the last request sent