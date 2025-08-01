package com.example.inventariskantor.ui.screen.barang

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.inventariskantor.data.local.entity.Barang
import com.example.inventariskantor.ui.viewmodel.BarangViewModel
import kotlinx.coroutines.launch

@Composable
fun BarangFormScreen(
    navController: NavController,
    viewModel: BarangViewModel,
    barangId: Int? = null
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var nama by remember { mutableStateOf("") }
    var kategori by remember { mutableStateOf("") }
    var jumlah by remember { mutableStateOf("") }
    var kondisi by remember { mutableStateOf("") }

    LaunchedEffect(barangId) {
        barangId?.let {
            val barang = viewModel.getBarangById(it)
            barang?.let {
                nama = it.nama
                kategori = it.kategori
                jumlah = it.jumlah.toString()
                kondisi = it.kondisi
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = if (barangId == null) "Tambah Data Barang" else "Edit Data Barang",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Barang") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = kategori,
            onValueChange = { kategori = it },
            label = { Text("Kategori") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = jumlah,
            onValueChange = { jumlah = it },
            label = { Text("Jumlah") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = kondisi,
            onValueChange = { kondisi = it },
            label = { Text("Kondisi") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (nama.isNotBlank() && kategori.isNotBlank() && jumlah.isNotBlank() && kondisi.isNotBlank()) {
                    scope.launch {
                        val barang = Barang(
                            id = barangId ?: 0,
                            nama = nama,
                            kategori = kategori,
                            jumlah = jumlah.toInt(),
                            kondisi = kondisi
                        )
                        if (barangId == null) {
                            viewModel.insertBarang(barang)
                        } else {
                            viewModel.updateBarang(barang)
                        }
                        navController.popBackStack()
                    }
                } else {
                    Toast.makeText(context, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan")
        }
    }
}
