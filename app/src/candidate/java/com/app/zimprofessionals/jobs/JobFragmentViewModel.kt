package com.app.zimprofessionals.jobs

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.jobs.data.AbstractJobRepository
import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.JobFilterType
import com.app.zimprofessionals.model.Like
import com.app.zimprofessionals.model.Unlike
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JobFragmentViewModel @Inject constructor(private val repository: AbstractJobRepository) :
    ViewModel() {

    private var _jobs = MutableLiveData<List<Job>>()
    val jobs: LiveData<List<Job>> = _jobs

    private var _likeJob = MutableLiveData<Unit>()
    val likeJob: LiveData<Unit> = _likeJob

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    private var _likeErrorResult = MutableLiveData<String>()
    val likeErrorResult: LiveData<String> = _likeErrorResult

    private var _currentFiltering = JobFilterType.ALL_JOBS

    fun getJobs() {
        viewModelScope.launch {
            val result = repository.getJobs(_currentFiltering)

            _jobs.value = result.getOrElse { errorMessage ->
                _errorResult.value = errorMessage.message
                return@launch
            }.items
        }
    }

    fun likeJob(jobId: Like) {
        viewModelScope.launch {
            val result = repository.likeJob(jobId)

            _likeJob.value = result.getOrElse { errorMessage ->
                _likeErrorResult.value = errorMessage.message
                return@launch
            }
        }
    }

    fun unlikeJob(jobId: Unlike) {
        viewModelScope.launch {
            val result = repository.unlikeJob(jobId)

            _likeJob.value = result.getOrElse { errorMessage ->
                _likeErrorResult.value = errorMessage.message
                return@launch
            }
        }
    }


    fun setFiltering(filterType: JobFilterType) {
        _currentFiltering = filterType
        getJobs()
    }
}

// TODO: Skills API
// TODO: Layouts for tablets and landscape orientation
// TODO: Animations