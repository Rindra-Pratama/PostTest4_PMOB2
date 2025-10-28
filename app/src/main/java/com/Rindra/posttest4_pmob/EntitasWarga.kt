package com.Rindra.posttest4_pmob

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Warga")
data class EntitasWarga(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val nik: Long,
    val kabupaten: String,
    val kecamatan: String,
    val desa: String,
    val rt: Int,
    val rw: Int,
    val gender: String,
    val statusPernikahan: String
)
