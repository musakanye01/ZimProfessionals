package com.app.zimprofessionals.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.databinding.FragmentDashboardBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardFragment : BaseFragment<FragmentDashboardBinding>() {

    private val viewModel: DashboardFragmentViewModel by viewModels()

    private val adapter = DashboardAdapter { jobId ->
        navigate(DashboardFragmentDirections.toJobDetailFragment(jobId))
    }

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentDashboardBinding =
        FragmentDashboardBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showLoadingIndicator(true)
        viewModel.getAppliedJobs()

        binding.listAppliedJobs.apply {
            adapter = this@DashboardFragment.adapter
            addItemDecoration(DividerItemDecoration(requireContext()))
        }

        viewModel.jobsList.observe(viewLifecycleOwner) {
            binding.textNoAppliedJobs.visibility = if (it.isNotEmpty()) {
                View.GONE
            } else {
                View.VISIBLE
            }
            showLoadingIndicator(false)
            adapter.submitList(it)
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showLoadingIndicator(false)
            showSnackBar(errorMessage)
        }
    }

    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}