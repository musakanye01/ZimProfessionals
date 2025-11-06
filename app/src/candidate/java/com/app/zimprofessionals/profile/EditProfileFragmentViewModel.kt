package com.app.zimprofessionals.profile

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.zimprofessionals.model.Profession
import com.app.zimprofessionals.model.Profile
import com.app.zimprofessionals.model.ProfilePicture
import com.app.zimprofessionals.model.Skill
import com.app.zimprofessionals.profile.data.AbstractProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class EditProfileFragmentViewModel @Inject constructor(private val repository: AbstractProfileRepository) :
    ViewModel() {

    private var _userDetails = MutableLiveData<Profile>()
    val userDetails: LiveData<Profile> = _userDetails

    private var _skills = MutableLiveData<List<Skill>>()
    val skills: LiveData<List<Skill>> = _skills

    private var _professions = MutableLiveData<List<Profession>>()
    val professions: LiveData<List<Profession>> = _professions

    private var _updateSuccess = MutableLiveData<String>()
    val updateSuccess: LiveData<String> = _updateSuccess

    private var _profileBitmap = MutableLiveData<Bitmap?>()
    val profileBitmap: LiveData<Bitmap?> = _profileBitmap

    private var _profileImageUpdate = MutableLiveData<ProfilePicture>()
    val profileImageUpdate: LiveData<ProfilePicture> = _profileImageUpdate

    private var _errorResult = MutableLiveData<String>()
    val errorResult: LiveData<String> = _errorResult

    fun updateUserDetails(profile: Profile) {
        viewModelScope.launch {
            val result = repository.updateProfile(profile)

            if(result.isSuccess){
                _updateSuccess.value = "Successfully updated details"
            }
        }
    }

    fun getProfile() {
        viewModelScope.launch {
            getSkills()
            getProfessions()

            val result = repository.getProfile()

            _userDetails.value = result.getOrElse { error ->
                _errorResult.value = error.message
                return@launch
            }
        }
    }

    private suspend fun updateProfilePicture(imageFile: File): Boolean {
        val result = repository.updateProfilePicture(imageFile)

        _profileImageUpdate.value = result.getOrElse { error ->
            _errorResult.value = error.message
            return false
        }
        return true
    }

    fun createScaledBitmap(requiredWidth: Int, requiredHeight: Int, uri: Uri, context: Context) {
        viewModelScope.launch {
            val originalFile = repository.createFileFromUri(context, uri)
            val bitmap = repository.createScaledBitmap(requiredWidth, requiredHeight, originalFile)
            if (bitmap != null) {
                val scaledFile = repository.createFileFromBitmap(bitmap, context)

                val update = updateProfilePicture(scaledFile)
                if (update) {
                    _profileBitmap.value = bitmap
                }
            }
        }
    }

    private suspend fun getSkills() {
        val skillsResult = repository.getSkills()

        _skills.value = skillsResult.getOrElse { error ->
            _errorResult.value = error.message
            emptyList()
        }
    }

    private suspend fun getProfessions() {
        val professionResult = repository.getProfessions()

        _professions.value = professionResult.getOrElse { error ->
            _errorResult.value = error.message
            emptyList()
        }
    }
}