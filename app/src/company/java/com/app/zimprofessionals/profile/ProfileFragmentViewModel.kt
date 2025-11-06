package com.app.zimprofessionals.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.model.CompanyProfile
import com.app.zimprofessionals.profile.data.AbstractProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileFragmentViewModel @Inject constructor(private val repository: AbstractProfileRepository) :
    ViewModel() {

    private var _profileDetails = MutableLiveData<CompanyProfile>()
    val profileDetails: LiveData<CompanyProfile> = _profileDetails

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun getProfile() {
        viewModelScope.launch {
            val result = repository.getProfile()

            _profileDetails.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }
}