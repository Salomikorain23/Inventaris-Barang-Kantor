package com.example.inventariskantor.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventariskantor.data.local.entity.Pengembalian
import com.example.inventariskantor.repository.PengembalianRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PengembalianViewModel(private val repository: PengembalianRepository) : ViewModel() {

    private val _pengembalian = MutableStateFlow<List<Pengembalian>>(emptyList())
    val pengembalian: StateFlow<List<Pengembalian>> get() = _pengembalian

    fun loadAll() {
        viewModelScope.launch {
            repository.getAll().collect {
                _pengembalian.value = it
            }
        }
    }

    suspend fun getById(id: Int): Pengembalian? {
        return repository.getById(id)
    }

    fun insert(pengembalian: Pengembalian) {
        viewModelScope.launch {
            repository.insert(pengembalian)
        }
    }

    fun update(pengembalian: Pengembalian) {
        viewModelScope.launch {
            repository.update(pengembalian)
        }
    }

    fun delete(pengembalian: Pengembalian) {
        viewModelScope.launch {
            repository.delete(pengembalian)
        }
    }

    fun insertPengembalian(pengembalian: Pengembalian, onDone: () -> Unit) {
        viewModelScope.launch {
            repository.insert(pengembalian)
            onDone()
        }
    }

    fun updatePengembalian(pengembalian: Pengembalian, onDone: () -> Unit) {
        viewModelScope.launch {
            repository.update(pengembalian)
            onDone()
        }
    }

}
