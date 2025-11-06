package com.app.zimprofessionals.jobs

import android.graphics.drawable.AnimatedVectorDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.ItemJobBinding
import com.app.zimprofessionals.model.Job
import com.bumptech.glide.Glide

class JobAdapter(
    private val onItemClickListener: (viewId: Int, job: Job, itemPosition: Int) -> Unit,
) : ListAdapter<Job, JobAdapter.ViewHolder>(Job.diffCallback) {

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
        private val onItemClickListener: (viewId: Int, job: Job, itemPosition: Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Job) {
            with(binding) {
                iconFlag.setImageResource(R.drawable.loading_indicator)
                val placeholder = (iconFlag.drawable as AnimatedVectorDrawable)
                placeholder.start()

                Glide.with(root.context).asBitmap().placeholder(placeholder)
                    .fallback(R.drawable.ic_flag).load(item.employerFlagUrl).into(iconFlag)

                job = item
                executePendingBindings()
                itemLoadingIndicator.visibility = View.GONE

                iconLikeJob.setOnClickListener {
                    itemLoadingIndicator.visibility = View.VISIBLE
                    onItemClickListener(it.id, item, adapterPosition)
                }
                btnApply.setOnClickListener { onItemClickListener(it.id, item, adapterPosition) }
                cardJob.setOnClickListener { onItemClickListener(it.id, item, adapterPosition) }
            }
        }
    }
}

