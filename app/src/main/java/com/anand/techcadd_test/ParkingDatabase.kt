package com.anand.techcadd_test

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [ParkedVehicles::class],
    version = 2,
    exportSchema = true
)

abstract class ParkingDatabase : RoomDatabase() {
    abstract fun ParkingDao(): ParkingDao

    companion object {
        private var parkingDatabase: ParkingDatabase? = null
        fun getInstance(context: Context): ParkingDatabase {
            if (parkingDatabase == null) {
                parkingDatabase =
                    Room.databaseBuilder(context, ParkingDatabase::class.java, "ParkingDatabase")
                        .allowMainThreadQueries().build()
            }
            return parkingDatabase!!
        }
    }
}