package com.dentalclinic.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.dentalclinic.app.adapters.ServiceAdapter
import com.dentalclinic.app.data.ServiceRepository
import com.dentalclinic.app.databinding.FragmentServicesBinding

class ServicesFragment : Fragment() {

    private var _binding: FragmentServicesBinding? = null
    private val binding get() = _binding!!
    private lateinit var serviceAdapter: ServiceAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentServicesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        serviceAdapter = ServiceAdapter { service ->
            Toast.makeText(
                requireContext(),
                "Learn more about ${service.name}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvServices.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = serviceAdapter
            setHasFixedSize(true)
        }

        serviceAdapter.submitList(ServiceRepository.getServices())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}