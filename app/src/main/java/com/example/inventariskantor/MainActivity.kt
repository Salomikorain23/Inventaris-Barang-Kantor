package com.example.inventariskantor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.inventariskantor.data.local.AppDatabase
import com.example.inventariskantor.navigation.AppNavHost
import com.example.inventariskantor.repository.*
import com.example.inventariskantor.ui.theme.AppTheme
import com.example.inventariskantor.utils.SharedPrefHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        SharedPrefHelper.init(this)
        val db = AppDatabase.getDatabase(context = this)
        val userRepository = UserRepository(db.userDao())
        val barangRepository = BarangRepository(db.barangDao())
        val peminjamanRepository = PeminjamanRepository(db.peminjamanDao())
        val pengembalianRepository = PengembalianRepository(db.pengembalianDao())


        setContent {
            AppTheme {
                val navController = rememberNavController()
                AppNavHost(
                    navController = navController,
                    userRepository = userRepository,
                    barangRepository = barangRepository,
                    peminjamanRepository = peminjamanRepository,
                    pengembalianRepository = pengembalianRepository

                )
            }
        }
    }
}
