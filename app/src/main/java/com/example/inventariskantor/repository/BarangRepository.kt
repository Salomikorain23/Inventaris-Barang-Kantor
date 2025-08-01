package com.example.inventariskantor.repository

import com.example.inventariskantor.data.local.dao.BarangDao
import com.example.inventariskantor.data.local.entity.Barang
import kotlinx.coroutines.flow.Flow

class BarangRepository(private val barangDao: BarangDao) {
    fun getAllBarang(): Flow<List<Barang>> = barangDao.getAllBarang()
    suspend fun insertBarang(barang: Barang) = barangDao.insertBarang(barang)
    suspend fun updateBarang(barang: Barang) = barangDao.updateBarang(barang)
    suspend fun deleteBarang(barang: Barang) = barangDao.deleteBarang(barang)
    suspend fun getBarangById(id: Int): Barang? = barangDao.getBarangById(id)
}
