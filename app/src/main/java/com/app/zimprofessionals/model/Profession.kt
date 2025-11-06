package com.app.zimprofessionals.model

import androidx.recyclerview.widget.DiffUtil

data class Profession(
    var id: String? = null,
    var name: String? = null,
    var namePl: String? = null,
    var refId: Int? = null,
    var count: Int? = null
) {
    companion object {

        val diffCallback = object : DiffUtil.ItemCallback<Profession>() {

            override fun areItemsTheSame(
                oldItem: Profession,
                newItem: Profession
            ): Boolean = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: Profession,
                newItem: Profession
            ): Boolean {
                return oldItem.id == newItem.id
                        && oldItem.name == newItem.name
                        && oldItem.refId == newItem.refId
                        && oldItem.count == newItem.count
            }
        }
    }
}

//data class Filters(
//    val experienceLevel: ExperienceLevel? = null,
//    var rating: Rating? = null,
//    val profession: Profession? = null,
//    val skill: Skill? = null
//)
