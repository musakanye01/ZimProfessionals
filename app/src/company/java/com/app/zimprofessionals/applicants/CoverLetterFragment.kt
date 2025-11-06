package com.app.zimprofessionals.applicants

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.databinding.FragmentCoverLetterBinding

class CoverLetterFragment : BaseFragment<FragmentCoverLetterBinding>() {

    private val args: CoverLetterFragmentArgs by navArgs()

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentCoverLetterBinding =
        FragmentCoverLetterBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.iconNavigateUp.setOnClickListener {
            findNavController().navigateUp()
        }
        binding.coverLetter.text = args.coverLetter
    }

}