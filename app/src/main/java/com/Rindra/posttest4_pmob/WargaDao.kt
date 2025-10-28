package com.Rindra.posttest4_pmob

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WargaDao {
    @Insert suspend fun insert(c: EntitasWarga)
    @Query("SELECT * FROM Warga ORDER BY id ASC")
    fun getAll(): Flow<List<EntitasWarga>>
    @Query("DELETE FROM Warga") suspend fun clear()
}