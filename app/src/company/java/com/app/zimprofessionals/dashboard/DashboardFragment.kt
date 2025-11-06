package com.app.zimprofessionals.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.databinding.FragmentDashboardBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardFragment : BaseFragment<FragmentDashboardBinding>() {

    private val viewModel: DashboardFragmentViewModel by viewModels()

    private val adapter = DashboardAdapter()
    override fun bindFragment(
        inflater: LayoutInflater, container: ViewGroup?, attachToRoot: Boolean
    ): FragmentDashboardBinding =
        FragmentDashboardBinding.inflate(inflater, container, attachToRoot)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.listProfessions.adapter = adapter
        val staggeredGridLayoutManager =
            binding.listProfessions.layoutManager as StaggeredGridLayoutManager
        staggeredGridLayoutManager.gapStrategy = 0
    }
}