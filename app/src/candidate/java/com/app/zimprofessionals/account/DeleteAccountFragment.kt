package com.app.zimprofessionals.account

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.FragmentDeleteAccountBinding
import com.app.zimprofessionals.ext.navigate
import com.app.zimprofessionals.model.Comment
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DeleteAccountFragment : DialogFragment() {

    private val viewModel: DeleteAccountViewModel by viewModels()

    private var _binding: FragmentDeleteAccountBinding? = null
    private val binding: FragmentDeleteAccountBinding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding =
            FragmentDeleteAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        with(binding) {
            btnCancelDeletion.setOnClickListener {
                dismiss()
            }

            btnConfirmDeletion.setOnClickListener {
                val comment = "${textComments.text}"
                viewModel.deleteAccount(Comment(comment))
            }
        }

        viewModel.deleteRequest.observe(viewLifecycleOwner) {
            if (it.success) {
                navigate(DeleteAccountFragmentDirections.toDeleteAccountResultFragment(it.message))
            } else {
                Snackbar.make(
                    requireView(),
                    getString(R.string.error_deleting_account),
                    Snackbar.LENGTH_LONG
                ).show()
            }
        }

        viewModel.errorResult.observe(viewLifecycleOwner) {
            Snackbar.make(requireView(), it, Snackbar.LENGTH_LONG).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}