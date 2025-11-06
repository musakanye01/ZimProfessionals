package com.app.zimprofessionals.jobs

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.zimprofessionals.databinding.ItemJobBinding
import com.app.zimprofessionals.model.Job

class JobAdapter(private val onItemClickListener: (viewId: Int, job: Job) -> Unit) :
    ListAdapter<Job, JobAdapter.ViewHolder>(Job.diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemJobBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding, onItemClickListener)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(
        private val binding: ItemJobBinding,
        private val onItemClickListener: (viewId: Int, job: Job) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Job) {
            with(binding) {
                itemLoadingIndicator.visibility = View.GONE

                job = item
                executePendingBindings()

                btnApplicants.setOnClickListener { view ->
                    onItemClickListener(view.id, item)
                }
                iconDeleteJob.setOnClickListener { view ->
                    itemLoadingIndicator.visibility = View.VISIBLE
                    onItemClickListener(view.id, item)
                }
                cardJob.setOnClickListener { view ->
                    onItemClickListener(view.id, item)
                }
            }
        }
    }
}
