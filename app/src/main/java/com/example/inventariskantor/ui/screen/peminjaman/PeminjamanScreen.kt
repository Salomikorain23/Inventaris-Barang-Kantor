package com.example.inventariskantor.ui.screen.peminjaman

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.inventariskantor.ui.viewmodel.PeminjamanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeminjamanScreen(
    navController: NavController,
    viewModel: PeminjamanViewModel
) {
    val context = LocalContext.current
    val peminjamanList by viewModel.peminjamanList.collectAsState(initial = emptyList())

    LaunchedEffect(true) {
        viewModel.loadAll()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Data Peminjaman Barang",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("peminjaman_form") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Data Peminjaman")
        }

        Spacer(modifier = Modifier.height(16.dp))

        peminjamanList.forEach { peminjaman ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Nama Peminjam: ${peminjaman.namaPeminjam}")
                    Text("Nama Barang: ${peminjaman.namaBarang}")
                    Text("Tanggal Pinjam: ${peminjaman.tanggalPinjam}")
                    Text("Tanggal Kembali: ${peminjaman.tanggalKembali}")

                    Spacer(modifier = Modifier.height(8.dp))

                    Row {
                        Button(
                            onClick = {
                                navController.navigate("peminjaman_form/${peminjaman.id}")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107))
                        ) {
                            Text("Edit")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = {
                                viewModel.delete(peminjaman)
                                Toast.makeText(context, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                        ) {
                            Text("Hapus", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
