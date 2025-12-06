package com.anand.techcadd_test

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.anand.techcadd_test.databinding.FragmentParkedBinding

class ParkedFragment : Fragment() {

    private var binding: FragmentParkedBinding? = null

    private lateinit var adapter: ParkedVehicleAdapter
    private lateinit var db: ParkingDatabase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentParkedBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = ParkingDatabase.getInstance(requireContext())

        binding?.rvParkedVehicles?.layoutManager = LinearLayoutManager(requireContext())

        val parkedList = db.ParkingDao().getAllParkedVehicles()

        adapter = ParkedVehicleAdapter(requireContext(),parkedList)
        binding?.rvParkedVehicles?.adapter = adapter
    }

}
