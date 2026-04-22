package com.example.clickbill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.clickbill.data.AppDatabase
import com.example.clickbill.data.model.Client
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ClientViewModel(application: Application) : AndroidViewModel(application) {
    private val clientDao = AppDatabase.getDatabase(application).clientDao()

    private val _clients = MutableStateFlow<List<Client>>(emptyList())
    val clients: StateFlow<List<Client>> = _clients.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        viewModelScope.launch {
            clientDao.getAllClients().collect {
                _clients.value = it
                _isLoading.value = false
            }
        }
    }

    fun addClient(client: Client) {
        viewModelScope.launch {
            clientDao.insertClient(client)
        }
    }

    fun updateClient(client: Client) {
        viewModelScope.launch {
            clientDao.updateClient(client)
        }
    }

    fun deleteClient(client: Client) {
        viewModelScope.launch {
            clientDao.deleteClient(client)
        }
    }
}
