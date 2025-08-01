package com.example.inventariskantor.data.local.dao

import androidx.room.*
import com.example.inventariskantor.data.local.entity.Peminjaman
import kotlinx.coroutines.flow.Flow

@Dao
interface PeminjamanDao {

    @Query("SELECT * FROM peminjaman")
    fun getAllPeminjaman(): Flow<List<Peminjaman>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPeminjaman(peminjaman: Peminjaman)

    @Update
    suspend fun updatePeminjaman(peminjaman: Peminjaman)

    @Delete
    suspend fun deletePeminjaman(peminjaman: Peminjaman)

    @Query("SELECT * FROM peminjaman WHERE id = :id")
    suspend fun getPeminjamanById(id: Int): Peminjaman?
}

