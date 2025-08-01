package com.example.inventariskantor.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.inventariskantor.repository.*
import com.example.inventariskantor.ui.screen.auth.LoginScreen
import com.example.inventariskantor.ui.screen.auth.RegisterScreen
import com.example.inventariskantor.ui.screen.barang.*
import com.example.inventariskantor.ui.screen.dashboard.DashboardScreen
import com.example.inventariskantor.ui.screen.peminjaman.*
import com.example.inventariskantor.ui.screen.pengembalian.*
import com.example.inventariskantor.ui.viewmodel.*

@Composable
fun AppNavHost(
    navController: NavHostController,
    userRepository: UserRepository,
    barangRepository: BarangRepository,
    peminjamanRepository: PeminjamanRepository,
    pengembalianRepository: PengembalianRepository,
    modifier: Modifier = Modifier
) {
    val barangViewModel: BarangViewModel = viewModel(
        factory = BarangViewModelFactory(barangRepository)
    )

    val peminjamanViewModel: PeminjamanViewModel = viewModel(
        factory = PeminjamanViewModelFactory(peminjamanRepository)
    )

    val pengembalianViewModel: PengembalianViewModel = viewModel(
        factory = PengembalianViewModelFactory(pengembalianRepository)
    )

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {
        composable("login") {
            LoginScreen(navController = navController, userRepository = userRepository)
        }

        composable("register") {
            RegisterScreen(navController = navController, userRepository = userRepository)
        }

        composable("dashboard") {
            DashboardScreen(navController = navController)
        }

        composable("barang") {
            BarangScreen(navController = navController, viewModel = barangViewModel)
        }

        composable("barang_form") {
            BarangFormScreen(navController = navController, viewModel = barangViewModel)
        }

        composable("barang_form/{barangId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("barangId")?.toIntOrNull()
            BarangFormScreen(
                navController = navController,
                viewModel = barangViewModel,
                barangId = id
            )
        }

        composable("peminjaman") {
            PeminjamanScreen(navController = navController, viewModel = peminjamanViewModel)
        }

        composable("peminjaman_form") {
            PeminjamanFormScreen(navController = navController, viewModel = peminjamanViewModel)
        }

        composable("peminjaman_form/{peminjamanId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("peminjamanId")?.toIntOrNull()
            PeminjamanFormScreen(
                navController = navController,
                viewModel = peminjamanViewModel,
                peminjamanId = id
            )
        }

        composable("pengembalian") {
            PengembalianScreen(navController = navController, viewModel = pengembalianViewModel)
        }

        composable("pengembalian_form") {
            PengembalianFormScreen(navController = navController, viewModel = pengembalianViewModel)
        }

        composable("pengembalian_form/{pengembalianId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("pengembalianId")?.toIntOrNull()
            PengembalianFormScreen(
                navController = navController,
                viewModel = pengembalianViewModel,
                pengembalianId = id
            )
        }
    }
}
