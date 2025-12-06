package com.anand.techcadd_test

import android.app.Dialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale
import java.util.concurrent.TimeUnit
import java.text.SimpleDateFormat



class ParkedVehicleAdapter(
    private val context: Context,
    private val list: List<ParkedVehicles>
) : RecyclerView.Adapter<ParkedVehicleAdapter.ParkedViewHolder>() {

    inner class ParkedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ownerName: TextView = itemView.findViewById(R.id.tvOwnerName)
        val vehicleNumber: TextView = itemView.findViewById(R.id.tvVehicleNumber)
        val parkInTime: TextView = itemView.findViewById(R.id.tvParkInTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParkedViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.parked_item, parent, false)
        return ParkedViewHolder(view)
    }

    override fun onBindViewHolder(holder: ParkedViewHolder, position: Int) {
        val item = list[position]

        holder.ownerName.text = item.ownerName
        holder.vehicleNumber.text = item.vehicleNumber

        val date = java.util.Date(item.parkInTime)
        val format = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        holder.parkInTime.text = format.format(date)

        holder.itemView.setOnClickListener {
            showDetailsDialog(item)
        }
    }

    override fun getItemCount(): Int = list.size

    private fun showDetailsDialog(vehicle: ParkedVehicles) {
        val dialog = Dialog(context)
        dialog.setContentView(R.layout.park_out_dialog)
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val tvOwner = dialog.findViewById<TextView>(R.id.tvDialogOwner)
        val tvVehicle = dialog.findViewById<TextView>(R.id.tvDialogVehicle)
        val tvParkIn = dialog.findViewById<TextView>(R.id.tvDialogParkIn)
        val tvPrice = dialog.findViewById<TextView>(R.id.tvTotalPrice)
        val btnParkOut = dialog.findViewById<Button>(R.id.btnParkOut)

        tvOwner.text = "Owner: ${vehicle.ownerName}"
        tvVehicle.text = "Vehicle: ${vehicle.vehicleNumber}"

        val date = java.util.Date(vehicle.parkInTime)
        val format = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        tvParkIn.text = "Parked In: ${format.format(date)}"

        val price = calculatePrice(vehicle.parkInTime)
        tvPrice.text = "Total Price: ₹$price"

        btnParkOut.setOnClickListener {

            dialog.dismiss()
        }

        dialog.show()
    }

    private fun calculatePrice(parkInTime: Long): Int {

        val currentTime = System.currentTimeMillis()
        val difference = currentTime - parkInTime

        val minutes = TimeUnit.MILLISECONDS.toMinutes(difference)

        if (minutes <= 60) {
            return 10
        }

        val extraMinutes = minutes - 60

        var extraPrice = 0

        var blocks = extraMinutes / 30

        if (extraMinutes % 30 != 0L) {
            blocks += 1
        }

        extraPrice = (blocks * 5).toInt()

        return 10 + extraPrice
    }


}
