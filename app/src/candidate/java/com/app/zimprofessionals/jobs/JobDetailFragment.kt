package com.app.zimprofessionals.jobs

import android.graphics.drawable.AnimatedVectorDrawable
import android.os.Bundle
import android.view.*
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentJobDetailBinding
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.model.Job
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class JobDetailFragment : BaseFragment<FragmentJobDetailBinding>() {

    private val viewModel: JobDetailFragmentViewModel by viewModels()
    private val args: JobDetailFragmentArgs by navArgs()

    private var jobItem: Job? = null

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentJobDetailBinding =
        FragmentJobDetailBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as MainActivity).supportActionBar?.title = null
        showLoadingIndicator(true)
        addMenu()
        viewModel.getJobDetails(args.jobId)

        viewModel.jobDetails.observe(viewLifecycleOwner) {
            jobItem = it
            showLoadingIndicator(false)
            displayJobDetails(it)
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showLoadingIndicator(false)
            showSnackBar(errorMessage)
        }
    }

    private fun addMenu() {
        val menuHost: MenuHost = requireActivity()

        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_apply, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                if (menuItem.itemId == R.id.apply) {
                    navigate(JobDetailFragmentDirections.toApplyFragment(args.jobId))
                    return true
                }
                return false
            }

            override fun onPrepareMenu(menu: Menu) {
                val applyMenu = menu.getItem(0)

                if (jobItem == null) return

                if (jobItem?.applicationId != null) {
                    applyMenu.title = getString(R.string.title_applied)
                    applyMenu.isEnabled = false
                } else {
                    applyMenu.title = getString(R.string.action_apply)
                    applyMenu.isEnabled = true
                }
            }

        }, viewLifecycleOwner)
    }

    private fun displayJobDetails(item: Job) {
        with(binding) {
            Glide.with(requireContext())
                .asBitmap()
                .placeholder(getLoadingIndicator(iconFlag))
                .fallback(R.drawable.ic_flag)
                .load(item.employerFlagUrl)
                .into(iconFlag)

            job = item
            executePendingBindings()
        }

        val menuHost: MenuHost = requireActivity()
        menuHost.invalidateMenu()
    }


    private fun showLoadingIndicator(isLoading: Boolean) {
        (requireActivity() as MainActivity).showLoadingIndicator(isLoading)
    }
}
