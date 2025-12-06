package com.anand.techcadd_test

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.anand.techcadd_test.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var binding: FragmentHomeBinding? = null
    private lateinit var db: ParkingDatabase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        db = ParkingDatabase.getInstance(requireContext())
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding?.btnRegisterVehicle?.setOnClickListener {
            openParkingDialog()
        }
    }

    private fun openParkingDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.parkin_dialog, null)

        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        val tvTime = dialogView.findViewById<TextView>(R.id.parkinTime)
        val etOwner = dialogView.findViewById<EditText>(R.id.etOwnerName)
        val etVehicle = dialogView.findViewById<EditText>(R.id.etVehNum)
        val btnParkIn = dialogView.findViewById<Button>(R.id.btnParkin)

        // Auto-set current time
        val now = System.currentTimeMillis()
        val hour = (now / (1000 * 60 * 60) % 24).toInt()
        val minute = (now / (1000 * 60) % 60).toInt()
        val formattedTime = "%02d:%02d".format(hour, minute)
        tvTime.text = "Time: $formattedTime"

        btnParkIn.setOnClickListener {
            val ownerName = etOwner.text.toString().trim()
            val vehicleNumber = etVehicle.text.toString().trim()

            if (ownerName.isEmpty() || vehicleNumber.isEmpty()) {
                Toast.makeText(requireContext(), "Enter all details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val vehicle = ParkedVehicles(
                ownerName = ownerName,
                vehicleNumber = vehicleNumber,
                parkInTime = formattedTime.toLong()
            )

            db.ParkingDao().addParkedVehicle(vehicle)

            Toast.makeText(requireContext(), "Vehicle Parked!", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}
