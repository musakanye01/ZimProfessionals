package com.app.zimprofessionals.dashboard

import androidx.lifecycle.ViewModel
import com.app.zimprofessionals.dashboard.data.AbstractProfessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DashboardFragmentViewModel @Inject constructor(repository: AbstractProfessionRepository) :
    ViewModel() {

}