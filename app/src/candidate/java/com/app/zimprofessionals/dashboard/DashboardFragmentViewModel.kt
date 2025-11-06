package com.app.zimprofessionals.dashboard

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
class DashboardFragmentViewModel @Inject constructor(private val repository: AbstractJobRepository) :
    ViewModel() {

    private var _jobsList = MutableLiveData<List<Job>>()
    val jobsList: LiveData<List<Job>> = _jobsList

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun getAppliedJobs() {
        viewModelScope.launch {
            val result = repository.getAppliedJobs()

            _jobsList.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }.items
        }
    }

}
// TODO: Rename jobResult to jobsList