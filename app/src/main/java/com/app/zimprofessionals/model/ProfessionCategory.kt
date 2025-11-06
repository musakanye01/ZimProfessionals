package com.app.zimprofessionals.model

import androidx.recyclerview.widget.DiffUtil

data class ProfessionCategory(var name: String, var id: String, var refId: String, var count: Int) {

    companion object {
        val diffCallback = object : DiffUtil.ItemCallback<ProfessionCategory>() {

            override fun areItemsTheSame(
                oldItem: ProfessionCategory,
                newItem: ProfessionCategory
            ): Boolean = oldItem.id == newItem.id

            override fun areContentsTheSame(
                oldItem: ProfessionCategory,
                newItem: ProfessionCategory
            ): Boolean {
                return oldItem.id == newItem.id
                        && oldItem.name == newItem.name
                        && oldItem.refId == newItem.refId
                        && oldItem.count == newItem.count
            }
        }
    }
}
