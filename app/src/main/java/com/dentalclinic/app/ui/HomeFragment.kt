package com.dentalclinic.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.dentalclinic.app.R
import com.dentalclinic.app.adapters.DoctorAdapter
import com.dentalclinic.app.data.AppointmentRepository
import com.dentalclinic.app.data.DoctorRepository
import com.dentalclinic.app.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var doctorAdapter: DoctorAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDoctorsRecyclerView()
        loadNextAppointment()
        setupClickListeners()
        animateViews()
    }

    private fun setupDoctorsRecyclerView() {
        doctorAdapter = DoctorAdapter { doctor ->
            Toast.makeText(
                requireContext(),
                "Book with ${doctor.name}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvDoctors.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = doctorAdapter
            setHasFixedSize(true)
        }

        doctorAdapter.submitList(DoctorRepository.getDoctors().take(5))
    }

    private fun loadNextAppointment() {
        val nextAppointment = AppointmentRepository.getUpcomingAppointments().firstOrNull()
        nextAppointment?.let { apt ->
            binding.apply {
                tvNextDoctorName.text = apt.doctorName
                tvNextService.text = apt.service
                tvNextDate.text = apt.date
                tvNextTime.text = apt.time
                tvNextInitials.text = apt.doctorInitials
                tvNextInitials.setBackgroundColor(apt.doctorColor)
            }
        }
    }

    private fun setupClickListeners() {
        binding.apply {
            // View All Appointments
            tvViewAllAppointments.setOnClickListener {
                activity?.let {
                    (it as? com.dentalclinic.app.MainActivity)?.let { main ->
                        main.findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(
                            R.id.bottom_navigation
                        )?.selectedItemId = R.id.appointmentsFragment
                    }
                }
            }

            // Quick Service Cards
            cardWhitening.setOnClickListener {
                showServiceToast("Teeth Whitening")
            }
            cardImplants.setOnClickListener {
                showServiceToast("Dental Implants")
            }
            cardOrthod.setOnClickListener {
                showServiceToast("Orthodontics")
            }
            cardCleaning.setOnClickListener {
                showServiceToast("Teeth Cleaning")
            }

            // Book button on next appointment
            btnViewDetails.setOnClickListener {
                Toast.makeText(requireContext(), "Opening appointment details…", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showServiceToast(service: String) {
        Toast.makeText(requireContext(), "Booking: $service", Toast.LENGTH_SHORT).show()
    }

    private fun animateViews() {
        val slideUp = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_up)
        val scaleIn = AnimationUtils.loadAnimation(requireContext(), R.anim.scale_in)
        val fadeIn = AnimationUtils.loadAnimation(requireContext(), R.anim.fade_in)

        binding.apply {
            cardNextAppointment.startAnimation(slideUp)
            cardNextAppointment.postDelayed({
                layoutQuickServices.startAnimation(fadeIn)
            }, 150)
            rvDoctors.postDelayed({
                rvDoctors.startAnimation(fadeIn)
            }, 300)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}