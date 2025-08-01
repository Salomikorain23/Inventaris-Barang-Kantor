package com.example.inventariskantor.repository

import com.example.inventariskantor.data.local.dao.PeminjamanDao
import com.example.inventariskantor.data.local.entity.Peminjaman
import kotlinx.coroutines.flow.Flow

class PeminjamanRepository(private val peminjamanDao: PeminjamanDao) {

    fun getAllPeminjaman(): Flow<List<Peminjaman>> = peminjamanDao.getAllPeminjaman()

    suspend fun insertPeminjaman(peminjaman: Peminjaman) {
        peminjamanDao.insertPeminjaman(peminjaman)
    }

    suspend fun updatePeminjaman(peminjaman: Peminjaman) {
        peminjamanDao.updatePeminjaman(peminjaman)
    }

    suspend fun deletePeminjaman(peminjaman: Peminjaman) {
        peminjamanDao.deletePeminjaman(peminjaman)
    }

    suspend fun getPeminjamanById(id: Int): Peminjaman? {
        return peminjamanDao.getPeminjamanById(id)
    }
}

