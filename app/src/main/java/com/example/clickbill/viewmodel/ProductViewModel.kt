package com.example.clickbill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.clickbill.data.AppDatabase
import com.example.clickbill.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {
    private val productDao = AppDatabase.getDatabase(application).productDao()
    
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        viewModelScope.launch {
            productDao.getAllProducts().collect {
                _products.value = it
                _isLoading.value = false
            }
        }
    }

    fun addProduct(
        name: String,
        sku: String?,
        category: String,
        price: Double,
        cost: Double,
        taxRate: Double,
        stock: Int,
        minStock: Int,
        description: String,
        unitOfMeasure: String
    ) {
        viewModelScope.launch {
            val priceCents = (price * 100).toLong()
            val costCents = (cost * 100).toLong()

            productDao.insertProduct(
                Product(
                    name = name,
                    sku = sku,
                    category = category,
                    unitPriceCents = priceCents,
                    costPriceCents = costCents,
                    taxRate = taxRate,
                    stock = stock,
                    minStock = minStock,
                    description = description,
                    unitOfMeasure = unitOfMeasure
                )
            )
        }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            productDao.deleteProduct(product)
        }
    }

    fun isSKUUnique(sku: String?): Boolean {
        return if (sku.isNullOrBlank()) true
        else !_products.value.any { it.sku?.equals(sku, ignoreCase = true) ?: false }
    }
}
