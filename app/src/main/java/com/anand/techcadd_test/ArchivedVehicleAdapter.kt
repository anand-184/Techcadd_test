package com.anand.techcadd_test

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ArchivedAdapter(
    private var archivedList: List<ParkedVehicles>
) : RecyclerView.Adapter<ArchivedAdapter.ArchivedViewHolder>() {

    class ArchivedViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val vehicleNumber: TextView = itemView.findViewById(R.id.tvVehicleNumber)
        val inTime: TextView = itemView.findViewById(R.id.tvParkInTime)
        val outTime: TextView = itemView.findViewById(R.id.tvParkOutTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArchivedViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.archieved_item, parent, false)
        return ArchivedViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArchivedViewHolder, position: Int) {
        val item = archivedList[position]

        holder.vehicleNumber.text = item.vehicleNumber
        holder.inTime.text = "In: ${item.inTime}"
        holder.outTime.text = "Out: ${item.outTime ?: "N/A"}"
    }

    override fun getItemCount(): Int {
        return archivedList.size
    }

    fun updateList(newList: List<ParkedVehicles>) {
        archivedList = newList
        notifyDataSetChanged()
    }
}
