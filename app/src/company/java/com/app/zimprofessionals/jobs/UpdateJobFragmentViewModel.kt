package com.app.zimprofessionals.jobs

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.jobs.data.AbstractJobRepository
import com.app.zimprofessionals.model.Job
import com.app.zimprofessionals.model.Skill
import com.app.zimprofessionals.model.UpdateJob
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UpdateJobFragmentViewModel @Inject constructor(private val repository: AbstractJobRepository) :
    ViewModel() {

    private var _jobResult = MutableLiveData<Job>()
    val jobResult: LiveData<Job> = _jobResult

    private var _jobUpdate = MutableLiveData<Job>()
    val jobUpdate: LiveData<Job> = _jobUpdate

    private var _skills = MutableLiveData<List<Skill>>()
    val skills: LiveData<List<Skill>> = _skills

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun getJobDetails(jobId: String) {
        viewModelScope.launch {
            val result = repository.getJob(jobId)

            getSkills()

            _jobResult.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }

    fun updateJob(job: UpdateJob) {
        viewModelScope.launch {
            val result = repository.updateJobDetails(job)

            _jobUpdate.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }

    private fun getSkills() {
        viewModelScope.launch {
            val skillsResult = repository.getSkills()

            _skills.value = skillsResult.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }
}