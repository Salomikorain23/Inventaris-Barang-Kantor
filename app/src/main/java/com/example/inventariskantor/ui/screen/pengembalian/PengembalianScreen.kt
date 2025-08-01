package com.example.inventariskantor.ui.screen.pengembalian

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.inventariskantor.data.local.entity.Pengembalian
import com.example.inventariskantor.ui.viewmodel.PengembalianViewModel

@Composable
fun PengembalianScreen(
    navController: NavController,
    viewModel: PengembalianViewModel
) {
    val context = LocalContext.current
    val pengembalianList = viewModel.pengembalian.collectAsState(initial = emptyList())

    LaunchedEffect(Unit) {
        viewModel.loadAll()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Data Pengembalian", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        // Tombol Tambah
        Button(
            onClick = {
                navController.navigate("pengembalian_form")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
        ) {
            Text("Tambah Data Pengembalian", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Daftar Pengembalian
        LazyColumn {
            items(pengembalianList.value) { pengembalian ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Nama Peminjam: ${pengembalian.namaPeminjam}")
                        Text("Nama Barang: ${pengembalian.namaBarang}")
                        Text("Tanggal Pinjam: ${pengembalian.tanggalPinjam}")
                        Text("Tanggal Kembali: ${pengembalian.tanggalKembali}")

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            IconButton(onClick = {
                                navController.navigate("pengembalian_form/${pengembalian.id}")
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Edit")
                            }

                            IconButton(onClick = {
                                viewModel.delete(pengembalian)
                                Toast.makeText(context, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}
