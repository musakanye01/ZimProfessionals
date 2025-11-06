package com.app.zimprofessionals.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.auth.data.AbstractAuthRepository
import com.app.zimprofessionals.model.AuthResponse
import com.app.zimprofessionals.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginFragmentViewModel @Inject constructor(private val repository: AbstractAuthRepository) :
    ViewModel() {

    private var _loginResult = MutableLiveData<AuthResponse>()
    val loginResult: LiveData<AuthResponse> = _loginResult

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun login(user: User) {
        viewModelScope.launch {
            val result = repository.login(user)

            _loginResult.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }
}