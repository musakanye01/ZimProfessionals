package com.app.zimprofessionals.dashboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.zimprofessionals.databinding.ItemAppliedJobBinding
import com.app.zimprofessionals.model.Job

class DashboardAdapter(private val onItemClickLister: (jobId: String) -> Unit) :
    ListAdapter<Job, DashboardAdapter.ViewHolder>(Job.diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemAppliedJobBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding, onItemClickLister)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(
        private val binding: ItemAppliedJobBinding,
        private val onItemClickLister: (jobId: String) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Job) {
            with(binding) {
                job = item
                executePendingBindings()

                root.setOnClickListener { onItemClickLister(item.id) }
            }
        }
    }
}