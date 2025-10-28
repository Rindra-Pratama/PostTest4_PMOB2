package com.Rindra.posttest4_pmob

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [EntitasWarga::class], version = 1, exportSchema = false)
abstract class AppExecutor : RoomDatabase() {
    abstract fun WargaDao(): WargaDao
}
