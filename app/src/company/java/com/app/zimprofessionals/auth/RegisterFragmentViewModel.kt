package com.app.zimprofessionals.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.auth.data.AbstractAuthRepository
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.model.Company
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterFragmentViewModel @Inject constructor(private val repository: AbstractAuthRepository) :
    ViewModel() {

    private var _signUpResult = MutableLiveData<AuthResponse>()
    val signUpResult: LiveData<AuthResponse> = _signUpResult

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun signUp(company: Company) = viewModelScope.launch {
        val result = repository.signUp(company)

        _signUpResult.value = result.getOrElse { error ->
            _errorResult.value = error.message
            return@launch
        }
    }
}