package com.app.zimprofessionals.candidates

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.zimprofessionals.databinding.ItemCandidateBinding
import com.app.zimprofessionals.model.Candidate

class CandidateAdapter :
    ListAdapter<Candidate, CandidateAdapter.ViewHolder>(Candidate.diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemCandidateBinding.inflate(layoutInflater, parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(private val binding: ItemCandidateBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Candidate) {
            with(binding) {
                candidate = item
                executePendingBindings()
            }
        }
    }
}