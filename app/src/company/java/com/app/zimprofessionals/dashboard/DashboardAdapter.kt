package com.app.zimprofessionals.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.zimprofessionals.databinding.ItemProfessionCategoryBinding
import com.app.zimprofessionals.model.ProfessionCategory

class DashboardAdapter :
    ListAdapter<ProfessionCategory, DashboardAdapter.ViewHolder>(ProfessionCategory.diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemProfessionCategoryBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(private val binding: ItemProfessionCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ProfessionCategory) {
            with(binding) {
                professionCategory = item
                executePendingBindings()
            }
        }
    }
}