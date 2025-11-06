package com.app.zimprofessionals.candidates

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.databinding.FragmentCandidateBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CandidateFragment : BaseFragment<FragmentCandidateBinding>() {

    private val viewModel: CandidateFragmentViewModel by viewModels()

    private val adapter = CandidateAdapter()

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentCandidateBinding =
        FragmentCandidateBinding.inflate(inflater, container, attachToRoot)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.listCandidates.adapter = adapter
    }

}