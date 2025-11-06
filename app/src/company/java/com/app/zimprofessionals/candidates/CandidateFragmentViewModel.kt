package com.app.zimprofessionals.candidates

import androidx.lifecycle.ViewModel
import com.app.zimprofessionals.candidates.data.AbstractCandidateRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CandidateFragmentViewModel @Inject constructor(repository: AbstractCandidateRepository) :
    ViewModel() {

}