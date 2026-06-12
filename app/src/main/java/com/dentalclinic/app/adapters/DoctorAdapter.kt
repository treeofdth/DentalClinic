package com.dentalclinic.app.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dentalclinic.app.data.Doctor
import com.dentalclinic.app.databinding.ItemDoctorBinding

class DoctorAdapter(
    private val onDoctorClick: (Doctor) -> Unit
) : ListAdapter<Doctor, DoctorAdapter.DoctorViewHolder>(DoctorDiffCallback()) {

    inner class DoctorViewHolder(
        private val binding: ItemDoctorBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(doctor: Doctor) {
            binding.apply {
                tvDoctorName.text = doctor.name
                tvDoctorSpecialty.text = doctor.specialty
                tvDoctorExperience.text = "${doctor.experience} yrs exp"
                tvRating.text = doctor.rating.toString()
                tvInitials.text = doctor.avatarInitials
                tvInitials.setBackgroundColor(doctor.avatarColor)

                // Rating stars (simple text representation)
                val stars = "★".repeat(doctor.rating.toInt()) +
                        if (doctor.rating % 1 >= 0.5f) "½" else ""
                tvStars.text = stars

                root.setOnClickListener { onDoctorClick(doctor) }

                // Availability indicator
                viewAvailable.setBackgroundColor(
                    if (doctor.isAvailable)
                        Color.parseColor("#10B981")
                    else
                        Color.parseColor("#EF4444")
                )
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoctorViewHolder {
        val binding = ItemDoctorBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DoctorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DoctorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class DoctorDiffCallback : DiffUtil.ItemCallback<Doctor>() {
        override fun areItemsTheSame(oldItem: Doctor, newItem: Doctor) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Doctor, newItem: Doctor) =
            oldItem == newItem
    }
}