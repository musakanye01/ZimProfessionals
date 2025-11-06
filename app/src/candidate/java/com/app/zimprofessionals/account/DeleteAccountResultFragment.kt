package com.app.zimprofessionals.account

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.fragment.app.DialogFragment
import androidx.navigation.fragment.navArgs
import com.app.zimprofessionals.BaseApp
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.databinding.FragmentDeleteAccountResultBinding

class DeleteAccountResultFragment : DialogFragment() {

    private var _binding: FragmentDeleteAccountResultBinding? = null
    private val binding: FragmentDeleteAccountResultBinding get() = _binding!!

    private val args: DeleteAccountResultFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDeleteAccountResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.titleAccountDeleted.text = args.deletionResult
        binding.btnDismiss.setOnClickListener {
            (requireActivity().application as BaseApp).auth.logout()
            val intent = Intent(requireContext(), MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}