package com.app.zimprofessionals.applicants

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.applicants.data.AbstractApplicantsRepository
import com.app.zimprofessionals.model.Applicant
import com.app.zimprofessionals.model.ApplicantResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ApplicantsFragmentViewModel @Inject constructor(private val repository: AbstractApplicantsRepository) :
    ViewModel() {

    private var _applicants = MutableLiveData<List<Applicant>>()
    val applicants: LiveData<List<Applicant>> = _applicants


    fun getApplicants(jobId: String) = viewModelScope.launch {
        val result = repository.viewApplicants(jobId)
        val response = result.getOrElse {
            ApplicantResponse(emptyList())
        }
        _applicants.value = response.items
    }
}