package com.app.zimprofessionals.profile

import android.content.Context
import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.model.CompanyProfile
import com.app.zimprofessionals.model.ProfilePicture
import com.app.zimprofessionals.profile.data.AbstractProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class EditProfileFragmentViewModel @Inject constructor(private val repository: AbstractProfileRepository) :
    ViewModel() {

    private var _profileDetails = MutableLiveData<CompanyProfile>()
    val profileDetails: LiveData<CompanyProfile> = _profileDetails

    private var _updateSuccess = MutableLiveData<String>()
    val updateSuccess: LiveData<String> = _updateSuccess

    private var _profileImageUpdate = MutableLiveData<ProfilePicture>()
    val profileImageUpdate: LiveData<ProfilePicture> = _profileImageUpdate

    private var _imageFile = MutableLiveData<File>()
    val imageFile: LiveData<File> = _imageFile

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    init {
        getProfile()
    }

    private fun getProfile() = viewModelScope.launch {
        val result = repository.getProfile()

        _profileDetails.value = result.getOrElse { error ->
            _errorResult.value = error.message
            return@launch
        }
    }

    fun updateProfilePicture(imageFile: File) {
        viewModelScope.launch {
            val result = repository.updateProfilePicture(imageFile)

            _profileImageUpdate.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }

    fun updateProfile(profile: CompanyProfile) = viewModelScope.launch {
        val result = repository.updateProfile(profile)

        if (result.isSuccess)
            _updateSuccess.value = "Profile Successfully updated"
    }

    fun createFileFromUri(context: Context, uri: Uri) {
        viewModelScope.launch {
            val file = repository.createFileFromUri(context, uri)
            _imageFile.value = file
        }
    }
}