package com.anand.techcadd_test

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "archived_vehicles")
data class ArchivedVehicles(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val ownerName: String,
    val vehicleNumber: String,
    val parkInTime: Long,
    val parkOutTime: Long,
    val totalPrice: Int
)