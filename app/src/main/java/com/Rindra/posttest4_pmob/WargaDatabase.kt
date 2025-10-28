package com.Rindra.posttest4_pmob

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [EntitasWarga::class], version = 1)
abstract class WargaDatabase : RoomDatabase() {
    abstract fun WargaDao(): WargaDao
}
