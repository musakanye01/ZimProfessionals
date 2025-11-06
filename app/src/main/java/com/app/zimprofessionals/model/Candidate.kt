package com.app.zimprofessionals.model

import androidx.recyclerview.widget.DiffUtil

data class Candidate(
    var name: String,
    var skill1Id: String? = null,
    var skill1Name: String? = null,
    var skill2Id: String? = null,
    var skill2Name: String? = null,
    var skill3Id: String? = null,
    var skill3Name: String? = null,
    var profileImage: ProfilePicture? = null,
    var profession: String = "",
){
    companion object{
        val diffCallback = object : DiffUtil.ItemCallback<Candidate>(){
            override fun areItemsTheSame(oldItem: Candidate, newItem: Candidate): Boolean {
                TODO("Not yet implemented")
            }

            override fun areContentsTheSame(oldItem: Candidate, newItem: Candidate): Boolean {
                TODO("Not yet implemented")
            }

        }
    }
}

// TODO: Refactor the fields to match those being returned by the server

