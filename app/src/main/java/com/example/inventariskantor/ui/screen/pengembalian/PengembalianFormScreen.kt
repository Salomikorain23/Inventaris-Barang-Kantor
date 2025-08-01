package com.example.inventariskantor.ui.screen.pengembalian

import android.app.DatePickerDialog
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.inventariskantor.data.local.entity.Pengembalian
import com.example.inventariskantor.ui.viewmodel.PengembalianViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PengembalianFormScreen(
    navController: NavController,
    viewModel: PengembalianViewModel,
    pengembalianId: Int? = null
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var namaPeminjam by remember { mutableStateOf("") }
    var namaBarang by remember { mutableStateOf("") }
    var tanggalPinjam by remember { mutableStateOf("") }
    var tanggalKembali by remember { mutableStateOf("") }

    LaunchedEffect(pengembalianId) {
        pengembalianId?.let { id ->
            val pengembalian = viewModel.getById(id)
            pengembalian?.let {
                namaPeminjam = it.namaPeminjam
                namaBarang = it.namaBarang
                tanggalPinjam = it.tanggalPinjam
                tanggalKembali = it.tanggalKembali
            }
        }
    }

    Column(modifier = Modifier.padding(24.dp)) {
        Text(
            text = if (pengembalianId == null) "Tambah Data Pengembalian" else "Edit Data Pengembalian",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = namaPeminjam,
            onValueChange = { namaPeminjam = it },
            label = { Text("Nama Peminjam") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = namaBarang,
            onValueChange = { namaBarang = it },
            label = { Text("Nama Barang") },
            modifier = Modifier.fillMaxWidth()
        )

        // Tanggal Pinjam dengan Icon Kalender
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = tanggalPinjam,
                onValueChange = { tanggalPinjam = it },
                label = { Text("Tanggal Pinjam (dd-MM-yyyy)") },
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = {
                showDatePicker(context) { selectedDate ->
                    tanggalPinjam = selectedDate
                }
            }) {
                Icon(Icons.Default.DateRange, contentDescription = "Pilih Tanggal")
            }
        }

        // Tanggal Kembali dengan Icon Kalender
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = tanggalKembali,
                onValueChange = { tanggalKembali = it },
                label = { Text("Tanggal Kembali (dd-MM-yyyy)") },
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = {
                showDatePicker(context) { selectedDate ->
                    tanggalKembali = selectedDate
                }
            }) {
                Icon(Icons.Default.DateRange, contentDescription = "Pilih Tanggal")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (namaPeminjam.isNotBlank() && namaBarang.isNotBlank() &&
                    tanggalPinjam.isNotBlank() && tanggalKembali.isNotBlank()
                ) {
                    val data = Pengembalian(
                        id = pengembalianId ?: 0,
                        namaPeminjam = namaPeminjam,
                        namaBarang = namaBarang,
                        tanggalPinjam = tanggalPinjam,
                        tanggalKembali = tanggalKembali
                    )
                    scope.launch {
                        if (pengembalianId == null) {
                            viewModel.insertPengembalian(data) {
                                Toast.makeText(context, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            }
                        } else {
                            viewModel.updatePengembalian(data) {
                                Toast.makeText(context, "Data berhasil diperbarui", Toast.LENGTH_SHORT).show()
                                navController.popBackStack()
                            }
                        }
                    }
                } else {
                    Toast.makeText(context, "Semua field wajib diisi", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
        ) {
            Text("Simpan", color = Color.White)
        }
    }
}

// Fungsi pemanggil DatePicker dan format tanggal
fun showDatePicker(context: android.content.Context, onDateSelected: (String) -> Unit) {
    val calendar = Calendar.getInstance()
    DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val selectedDate = Calendar.getInstance()
            selectedDate.set(year, month, dayOfMonth)
            val format = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
            onDateSelected(format.format(selectedDate.time))
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    ).show()
}
