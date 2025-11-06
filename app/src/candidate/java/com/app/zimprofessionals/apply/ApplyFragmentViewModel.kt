package com.app.zimprofessionals.apply

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.apply.data.AbstractApplyRepository
import com.app.zimprofessionals.model.Apply
import com.app.zimprofessionals.model.ApplyResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ApplyFragmentViewModel @Inject constructor(private val repository: AbstractApplyRepository) :
    ViewModel() {

    private var _applicationResult = MutableLiveData<ApplyResponse>()
    val applicationResult: LiveData<ApplyResponse> = _applicationResult

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun applyForJob(application: Apply) {
        viewModelScope.launch {
            val result = repository.apply(application)

            _applicationResult.value = result.getOrElse { error ->
                _errorResult.value = error.message
                null
            }
        }
    }
}