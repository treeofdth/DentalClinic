package com.dentalclinic.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.dentalclinic.app.adapters.DoctorAdapter
import com.dentalclinic.app.data.DoctorRepository
import com.dentalclinic.app.databinding.FragmentDoctorsBinding

class DoctorsFragment : Fragment() {

    private var _binding: FragmentDoctorsBinding? = null
    private val binding get() = _binding!!
    private lateinit var doctorAdapter: DoctorAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDoctorsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        doctorAdapter = DoctorAdapter { doctor ->
            Toast.makeText(
                requireContext(),
                "Book appointment with ${doctor.name}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvDoctors.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = doctorAdapter
            setHasFixedSize(true)
        }

        doctorAdapter.submitList(DoctorRepository.getDoctors())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}