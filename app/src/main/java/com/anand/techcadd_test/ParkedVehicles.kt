package com.anand.techcadd_test

import androidx.room.Entity

@Entity(tableName = "parked_Vehicles")
data class ParkedVehicles(
    val ownerName: String = "",
    val vehicleNumber: String = "",
    val parkInTime: Long= 0L
)
