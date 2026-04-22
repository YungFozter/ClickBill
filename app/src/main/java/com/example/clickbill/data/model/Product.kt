package com.example.clickbill.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val sku: String? = null,
    val category: String = "General",
    
    // Precios y Finanzas (En centavos para precisión total)
    val unitPriceCents: Long,
    val costPriceCents: Long = 0L,
    val taxRate: Double = 0.0, // Ej: 0.16 para 16%
    
    // Inventario
    val stock: Int = 0,
    val minStock: Int = 0,
    val location: String? = null,
    val supplier: String? = null,
    
    // Datos para Documentos
    val description: String = "",
    val unitOfMeasure: String = "Unidad", // Unidad, Servicio, Kg, Metro, etc.
    val discountAllowed: Boolean = true,
    
    val isActive: Boolean = true,
    val imagePath: String? = null
)
