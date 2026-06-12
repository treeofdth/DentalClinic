package com.dentalclinic.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.dentalclinic.app.adapters.AppointmentAdapter
import com.dentalclinic.app.data.AppointmentRepository
import com.dentalclinic.app.databinding.FragmentAppointmentsBinding

class AppointmentsFragment : Fragment() {

    private var _binding: FragmentAppointmentsBinding? = null
    private val binding get() = _binding!!

    private lateinit var appointmentAdapter: AppointmentAdapter
    private var showingUpcoming = true

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAppointmentsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupTabs()
        setupBookButton()
        loadUpcoming()
    }

    private fun setupRecyclerView() {
        appointmentAdapter = AppointmentAdapter { appointment ->
            Toast.makeText(
                requireContext(),
                "Appointment with ${appointment.doctorName} on ${appointment.date}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvAppointments.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = appointmentAdapter
            setHasFixedSize(false)
        }
    }

    private fun setupTabs() {
        binding.apply {
            btnUpcoming.setOnClickListener {
                if (!showingUpcoming) {
                    showingUpcoming = true
                    loadUpcoming()
                    updateTabState()
                }
            }
            btnPast.setOnClickListener {
                if (showingUpcoming) {
                    showingUpcoming = false
                    loadPast()
                    updateTabState()
                }
            }
        }
    }

    private fun updateTabState() {
        binding.apply {
            if (showingUpcoming) {
                btnUpcoming.setBackgroundResource(com.dentalclinic.app.R.drawable.btn_gradient_primary)
                btnPast.setBackgroundResource(com.dentalclinic.app.R.drawable.btn_glass_outline)
            } else {
                btnUpcoming.setBackgroundResource(com.dentalclinic.app.R.drawable.btn_glass_outline)
                btnPast.setBackgroundResource(com.dentalclinic.app.R.drawable.btn_gradient_primary)
            }
        }
    }

    private fun loadUpcoming() {
        val list = AppointmentRepository.getUpcomingAppointments()
        appointmentAdapter.submitList(list)
        binding.tvEmptyState.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun loadPast() {
        val list = AppointmentRepository.getPastAppointments()
        appointmentAdapter.submitList(list)
        binding.tvEmptyState.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun setupBookButton() {
        binding.fabBookAppointment.setOnClickListener {
            Toast.makeText(requireContext(), "Opening booking form…", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}