package com.app.zimprofessionals.feed

import android.view.LayoutInflater
import android.view.ViewGroup
import com.app.zimprofessionals.BaseFragment
import com.app.zimprofessionals.databinding.FragmentFeedBinding

class FeedFragment : BaseFragment<FragmentFeedBinding>() {

    override fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): FragmentFeedBinding = FragmentFeedBinding.inflate(inflater, container, attachToRoot)


}