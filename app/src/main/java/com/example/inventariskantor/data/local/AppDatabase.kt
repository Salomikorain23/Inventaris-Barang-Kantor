package com.example.inventariskantor.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.inventariskantor.data.local.dao.*
import com.example.inventariskantor.data.local.entity.*

@Database(
    entities = [User::class, Barang::class, Peminjaman::class, Pengembalian::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun barangDao(): BarangDao
    abstract fun peminjamanDao(): PeminjamanDao

    abstract fun pengembalianDao(): PengembalianDao
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "inventaris_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
