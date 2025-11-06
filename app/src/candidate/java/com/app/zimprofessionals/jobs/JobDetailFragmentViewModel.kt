package com.app.zimprofessionals.jobs

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.jobs.data.AbstractJobRepository
import com.app.zimprofessionals.model.Job
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JobDetailFragmentViewModel @Inject constructor(private val repository: AbstractJobRepository) :
    ViewModel() {

    private var _jobDetails = MutableLiveData<Job>()
    val jobDetails: LiveData<Job> = _jobDetails

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun getJobDetails(jobId: String) {
        viewModelScope.launch {
            val result = repository.getJobDetails(jobId)

            _jobDetails.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }
}