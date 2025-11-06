package com.app.zimprofessionals.apply

import android.os.Bundle
import android.view.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentApplyBinding
import com.app.zimprofessionals.model.Apply
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ApplyFragment : BaseFragment<FragmentApplyBinding>() {

    private val viewModel: ApplyFragmentViewModel by viewModels()
    private val args: ApplyFragmentArgs by navArgs()

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentApplyBinding = FragmentApplyBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            getString(R.string.title_cover_letter)

        addMenu()

        viewModel.applicationResult.observe(viewLifecycleOwner) {
            showSnackBar("Successfully Applied")
            findNavController().navigateUp()
        }

        viewModel.errorResult.observe(viewLifecycleOwner) { errorMessage ->
            showSnackBar(errorMessage)
            findNavController().navigateUp()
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
                    applyForJob()
                    return true
                }
                return false
            }

        }, viewLifecycleOwner)
    }

    private fun applyForJob() {
        val jobId = args.jobId
        val coverLetter = "${binding.coverLetter.text}"

        val application = Apply(jobId, coverLetter)
        viewModel.applyForJob(application)
    }
}

// TODO: Add validation