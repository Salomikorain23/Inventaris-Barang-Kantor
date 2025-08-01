package com.example.inventariskantor.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventariskantor.data.local.entity.Peminjaman
import com.example.inventariskantor.repository.PeminjamanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PeminjamanViewModel(private val repository: PeminjamanRepository) : ViewModel() {

    private val _peminjamanList = MutableStateFlow<List<Peminjaman>>(emptyList())
    val peminjamanList: StateFlow<List<Peminjaman>> = _peminjamanList.asStateFlow()

    init {
        loadPeminjaman()
    }

    private fun loadPeminjaman() {
        viewModelScope.launch {
            repository.getAllPeminjaman().collect {
                _peminjamanList.value = it
            }
        }
    }

    fun getById(id: Int, onResult: (Peminjaman?) -> Unit) {
        viewModelScope.launch {
            val result = repository.getPeminjamanById(id)
            onResult(result)
        }
    }

    fun insertPeminjaman(peminjaman: Peminjaman, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.insertPeminjaman(peminjaman)
            onSuccess()
        }
    }

    fun updatePeminjaman(peminjaman: Peminjaman, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.updatePeminjaman(peminjaman)
            onSuccess()
        }
    }

    fun deletePeminjaman(peminjaman: Peminjaman, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.deletePeminjaman(peminjaman)
            onSuccess()
        }
    }

    fun loadAll() {
        viewModelScope.launch {
            repository.getAllPeminjaman().collect {
                _peminjamanList.value = it
            }
        }
    }

    fun delete(peminjaman: Peminjaman) {
        viewModelScope.launch {
            repository.deletePeminjaman(peminjaman)
        }
    }

}
