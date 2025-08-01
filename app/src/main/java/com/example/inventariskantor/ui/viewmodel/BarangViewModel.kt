package com.example.inventariskantor.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.inventariskantor.data.local.entity.Barang
import com.example.inventariskantor.repository.BarangRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BarangViewModel(private val repository: BarangRepository) : ViewModel() {

    val barangList: StateFlow<List<Barang>> = repository.getAllBarang()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insertBarang(barang: Barang) {
        viewModelScope.launch {
            repository.insertBarang(barang)
        }
    }

    fun updateBarang(barang: Barang) {
        viewModelScope.launch {
            repository.updateBarang(barang)
        }
    }

    fun deleteBarang(barang: Barang) {
        viewModelScope.launch {
            repository.deleteBarang(barang)
        }
    }

    suspend fun getBarangById(id: Int): Barang? {
        return repository.getBarangById(id)
    }

    fun loadBarang() {
        // Optional jika kamu ingin trigger pemuatan manual
    }
}
