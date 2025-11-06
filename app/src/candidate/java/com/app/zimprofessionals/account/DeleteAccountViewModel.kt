package com.app.zimprofessionals.account

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.model.Comment
import com.app.zimprofessionals.model.DeleteAccount
import com.app.zimprofessionals.profile.data.AbstractProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DeleteAccountViewModel @Inject constructor(private val repository: AbstractProfileRepository) :
    ViewModel() {

    private var _deleteRequest = MutableLiveData<DeleteAccount>()
    val deleteRequest: LiveData<DeleteAccount> = _deleteRequest

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun deleteAccount(comment: Comment) {
        viewModelScope.launch {
            val result = repository.deleteAccount(comment)

            _deleteRequest.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }
}