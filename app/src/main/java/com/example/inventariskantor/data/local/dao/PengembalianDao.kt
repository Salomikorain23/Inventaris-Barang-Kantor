package com.example.inventariskantor.data.local.dao

import androidx.room.*
import com.example.inventariskantor.data.local.entity.Pengembalian
import kotlinx.coroutines.flow.Flow

@Dao
interface PengembalianDao {
    @Query("SELECT * FROM pengembalian")
    fun getAll(): Flow<List<Pengembalian>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(pengembalian: Pengembalian)

    @Update
    suspend fun update(pengembalian: Pengembalian)

    @Delete
    suspend fun delete(pengembalian: Pengembalian)

    @Query("SELECT * FROM pengembalian WHERE id = :id")
    suspend fun getById(id: Int): Pengembalian?
}

