package com.app.zimprofessionals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.auth.data.AbstractAuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(private val repository: AbstractAuthRepository) : ViewModel(){

    init {
        viewModelScope.launch {
            wakeUpServer()
        }
    }

    private suspend fun wakeUpServer() {
        repository.wakeUpServer()
    }
}