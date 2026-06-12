package com.dentalclinic.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.dentalclinic.app.data.DentalService
import com.dentalclinic.app.databinding.ItemServiceBinding

class ServiceAdapter(
    private val onServiceClick: (DentalService) -> Unit
) : ListAdapter<DentalService, ServiceAdapter.ServiceViewHolder>(ServiceDiffCallback()) {

    inner class ServiceViewHolder(
        private val binding: ItemServiceBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(service: DentalService) {
            binding.apply {
                tvServiceName.text = service.name
                tvServiceDescription.text = service.description
                tvDuration.text = "⏱ ${service.duration}"
                tvPrice.text = "From ${service.priceFrom}"
                tvIcon.text = service.icon
                cardServiceBg.setBackgroundResource(service.gradientRes)

                root.setOnClickListener { onServiceClick(service) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val binding = ItemServiceBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ServiceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class ServiceDiffCallback : DiffUtil.ItemCallback<DentalService>() {
        override fun areItemsTheSame(old: DentalService, new: DentalService) = old.id == new.id
        override fun areContentsTheSame(old: DentalService, new: DentalService) = old == new
    }
}