package com.app.zimprofessionals.applicants

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.zimprofessionals.databinding.ItemApplicantBinding
import com.app.zimprofessionals.model.Applicant

class ApplicantAdapter(private val onItemClickListener: (coverLetter: String) -> Unit) :
    ListAdapter<Applicant, ApplicantAdapter.ViewHolder>(Applicant.diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemApplicantBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding, onItemClickListener)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(
        private val binding: ItemApplicantBinding,
        private val onItemClickListener: (coverLetter: String) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Applicant) {
            with(binding) {
                applicant = item
                executePendingBindings()

                btnViewCoverLetter.setOnClickListener {
                    if (!item.coverLetter.isNullOrEmpty()) onItemClickListener(item.coverLetter!!)
                }
            }
        }
    }
}