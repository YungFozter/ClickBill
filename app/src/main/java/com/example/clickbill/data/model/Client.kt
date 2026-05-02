package com.example.clickbill.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clients")
data class Client(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val taxId: String,
    val phone: String,
    val email: String,
    val address: String = "",
    val iconName: String = "Person",
    val isPriority: Boolean = false,
    val imagePath: String? = null
)
