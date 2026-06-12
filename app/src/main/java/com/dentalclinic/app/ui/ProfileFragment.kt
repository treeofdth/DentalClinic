package com.dentalclinic.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.dentalclinic.app.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
        loadUserData()
    }

    private fun loadUserData() {
        binding.apply {
            tvUserName.text = "Alex Johnson"
            tvUserEmail.text = "alex.johnson@email.com"
            //tvUserPhone.text = "+1 (555) 012-3456"
            tvPatientId.text = "Patient ID: #DC-2024-0142"
            tvUserInitials.text = "AJ"
            tvTotalVisits.text = "12"
            tvNextVisit.text = "Tomorrow"
            tvMemberSince.text = "2023"
        }
    }

    private fun setupClickListeners() {
        binding.apply {
            cardPersonalInfo.setOnClickListener { showToast("Personal Information") }
            cardMedicalHistory.setOnClickListener { showToast("Medical History") }
            cardNotifications.setOnClickListener { showToast("Notifications") }
            cardPrivacy.setOnClickListener { showToast("Privacy & Security") }
            cardHelp.setOnClickListener { showToast("Help & Support") }

            btnEditProfile.setOnClickListener { showToast("Edit Profile") }

            btnLogout.setOnClickListener {
                showToast("Logging out…")
            }
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}