package com.example.inventariskantor.ui.screen.barang

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.inventariskantor.data.local.entity.Barang
import com.example.inventariskantor.repository.BarangRepository
import com.example.inventariskantor.ui.viewmodel.BarangViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarangScreen(
    navController: NavController,
    viewModel: BarangViewModel
) {
    val listBarang by viewModel.barangList.collectAsState(initial = emptyList())
    val context = LocalContext.current

    LaunchedEffect(true) {
        viewModel.loadBarang()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Data Barang Inventaris",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("barang_form") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Data Barang")
        }

        Spacer(modifier = Modifier.height(16.dp))

        listBarang.forEach { barang ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Nama: ${barang.nama}")
                    Text("Kategori: ${barang.kategori}")
                    Text("Jumlah: ${barang.jumlah}")
                    Text("Kondisi: ${barang.kondisi}")

                    Row(modifier = Modifier.padding(top = 8.dp)) {
                        Button(
                            onClick = {
                                navController.navigate("barang_form/${barang.id}")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107))
                        ) {
                            Text("Edit")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = {
                                viewModel.deleteBarang(barang)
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
