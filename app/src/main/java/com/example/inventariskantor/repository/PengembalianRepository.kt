package com.example.inventariskantor.repository

import com.example.inventariskantor.data.local.dao.PengembalianDao
import com.example.inventariskantor.data.local.entity.Pengembalian
import kotlinx.coroutines.flow.Flow

class PengembalianRepository(private val dao: PengembalianDao) {

    fun getAll(): Flow<List<Pengembalian>> = dao.getAll()
    suspend fun getById(id: Int): Pengembalian? = dao.getById(id)
    suspend fun insert(pengembalian: Pengembalian) = dao.insert(pengembalian)
    suspend fun update(pengembalian: Pengembalian) = dao.update(pengembalian)

    suspend fun delete(pengembalian: Pengembalian) = dao.delete(pengembalian)
}
