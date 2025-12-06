package com.anand.techcadd_test

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

interface ParkingDao {
    @Insert
    fun addParkedVehicle(parkedVehicle: ParkedVehicles)
    @Query("SELECT * FROM parked_Vehicles")
    fun getAllParkedVehicles(): List<ParkedVehicles>
    @Query("DELETE FROM parked_Vehicles WHERE vehicleNumber = :vehicleNumber")
    fun parkOutParkedVehicle(vehicleNumber: String)

    @Insert
    fun insertArchivedVehicle(archived: ArchivedVehicles)

    @Query("SELECT * FROM archived_vehicles ORDER BY id DESC")
    fun getAllArchivedVehicles(): List<ArchivedVehicles>

    @Delete
    fun deleteArchivedVehicle(vehicle: ArchivedVehicles)






}