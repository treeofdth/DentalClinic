package com.dentalclinic.app.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dentalclinic.app.R
import com.dentalclinic.app.data.Appointment
import com.dentalclinic.app.data.AppointmentStatus
import com.dentalclinic.app.databinding.ItemAppointmentBinding

class AppointmentAdapter(
    private val onItemClick: (Appointment) -> Unit
) : ListAdapter<Appointment, AppointmentAdapter.AppointmentViewHolder>(AppointmentDiffCallback()) {

    inner class AppointmentViewHolder(
        private val binding: ItemAppointmentBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(appointment: Appointment) {
            binding.apply {
                tvDoctorName.text = appointment.doctorName
                tvSpecialty.text = appointment.doctorSpecialty
                tvDate.text = appointment.date
                tvTime.text = appointment.time
                tvService.text = appointment.service
                tvInitials.text = appointment.doctorInitials
                tvInitials.setBackgroundColor(appointment.doctorColor)

                // Status chip
                val (statusText, statusBg, statusColor) = when (appointment.status) {
                    AppointmentStatus.CONFIRMED -> Triple(
                        "Confirmed",
                        R.drawable.status_chip_confirmed,
                        "#10B981"
                    )
                    AppointmentStatus.PENDING -> Triple(
                        "Pending",
                        R.drawable.status_chip_pending,
                        "#F59E0B"
                    )
                    AppointmentStatus.CANCELLED -> Triple(
                        "Cancelled",
                        R.drawable.status_chip_confirmed, // reuse, color overrides
                        "#EF4444"
                    )
                    AppointmentStatus.COMPLETED -> Triple(
                        "Completed",
                        R.drawable.status_chip_confirmed,
                        "#8B5CF6"
                    )
                }
                tvStatus.text = statusText
                tvStatus.setBackgroundResource(statusBg)
                tvStatus.setTextColor(Color.parseColor(statusColor))

                root.setOnClickListener { onItemClick(appointment) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppointmentViewHolder {
        val binding = ItemAppointmentBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AppointmentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AppointmentViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class AppointmentDiffCallback : DiffUtil.ItemCallback<Appointment>() {
        override fun areItemsTheSame(old: Appointment, new: Appointment) = old.id == new.id
        override fun areContentsTheSame(old: Appointment, new: Appointment) = old == new
    }
}