package com.app.zimprofessionals.applicants

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.app.zimprofessionals.databinding.FragmentApplicantsBinding
import com.app.zimprofessionals.ext.navigate
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ApplicantsFragment : BottomSheetDialogFragment() {

    private val viewModel: ApplicantsFragmentViewModel by viewModels()
    private val adapter = ApplicantAdapter { coverLetter ->
        navigate(ApplicantsFragmentDirections.toCoverLetterFragment(coverLetter))
    }
    private var _binding: FragmentApplicantsBinding? = null
    private val binding get() = _binding!!

    private val args: ApplicantsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        _binding = FragmentApplicantsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.textJobTitle.text = args.jobTitle
        binding.listApplicants.adapter = adapter

        viewModel.getApplicants(args.jobId)

        binding.iconNavigateUp.setOnClickListener {
            findNavController().navigateUp()
        }
        viewModel.applicants.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}