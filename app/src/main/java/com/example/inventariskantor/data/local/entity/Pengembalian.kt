package com.example.inventariskantor.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pengembalian")
data class Pengembalian(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaPeminjam: String,
    val namaBarang: String,
    val tanggalKembali: String,
    val tanggalPinjam: String

)

