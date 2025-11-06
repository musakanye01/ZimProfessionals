package com.app.zimprofessionals.jobs

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.jobs.data.AbstractJobRepository
import com.app.zimprofessionals.model.DeleteJob
import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.JobResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class JobFragmentViewModel @Inject constructor(private val repository: AbstractJobRepository) :
    ViewModel() {

    private var _jobs = MutableLiveData<List<Job>>()
    val jobs: LiveData<List<Job>> = _jobs

    private var _deletedJob = MutableLiveData<Unit>()
    val deleteJob: LiveData<Unit> = _deletedJob

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun getJobs() {
        viewModelScope.launch {
            val result = repository.getJobs()

            _jobs.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }.items
        }
    }

    fun deleteJob(job: DeleteJob) {
        viewModelScope.launch {
            val result = repository.deleteJob(job)

            _deletedJob.value = result
        }
    }
}