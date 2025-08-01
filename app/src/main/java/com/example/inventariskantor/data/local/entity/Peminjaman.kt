package com.example.inventariskantor.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "peminjaman")
data class Peminjaman(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaPeminjam: String,
    val namaBarang: String,
    val tanggalPinjam: String,
    val tanggalKembali: String

)
