package com.app.zimprofessionals.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.model.Profile
import com.app.zimprofessionals.profile.data.AbstractProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class ProfileFragmentViewModel @Inject constructor(private val repository: AbstractProfileRepository) :
    ViewModel() {

    private var _userDetails = MutableLiveData<Profile>()
    val userDetails: LiveData<Profile> = _userDetails

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun getProfile() {
        viewModelScope.launch {
            val result = repository.getProfile()

            _userDetails.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }
}