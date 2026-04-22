package com.example.clickbill.viewmodel

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.net.toUri
import androidx.lifecycle.AndroidViewModel
import java.io.File
import java.io.FileOutputStream

class IssuerViewModel(application: Application) : AndroidViewModel(application) {
    private val sharedPrefs = application.getSharedPreferences("clickbill_prefs", Context.MODE_PRIVATE)

    var businessName by mutableStateOf(sharedPrefs.getString("business_name", "Tu Negocio") ?: "Tu Negocio")
        private set

    var nit by mutableStateOf(sharedPrefs.getString("business_nit", "") ?: "")
        private set

    var address by mutableStateOf(sharedPrefs.getString("business_address", "") ?: "")
        private set

    var phone by mutableStateOf(sharedPrefs.getString("business_phone", "") ?: "")
        private set

    var logoPath by mutableStateOf(sharedPrefs.getString("business_logo", null))
        private set

    var brandColor by mutableStateOf(sharedPrefs.getString("brand_color", "#0D47A1") ?: "#0D47A1")
        private set

    fun updateIssuer(
        newName: String,
        newNit: String,
        newAddress: String,
        newPhone: String,
        newLogoUri: String?,
        newBrandColor: String
    ) {
        val context = getApplication<Application>().applicationContext
        
        // Si hay una nueva URI de imagen, la copiamos a almacenamiento interno
        val finalPath = if (newLogoUri != null && newLogoUri.startsWith("content://")) {
            saveImageToInternalStorage(context, newLogoUri.toUri())
        } else {
            newLogoUri ?: logoPath
        }

        businessName = newName
        nit = newNit
        address = newAddress
        phone = newPhone
        logoPath = finalPath
        brandColor = newBrandColor

        sharedPrefs.edit().apply {
            putString("business_name", newName)
            putString("business_nit", newNit)
            putString("business_address", newAddress)
            putString("business_phone", newPhone)
            putString("business_logo", finalPath)
            putString("brand_color", newBrandColor)
            apply()
        }
    }

    private fun saveImageToInternalStorage(context: Context, uri: Uri): String? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val file = File(context.filesDir, "business_logo.png")
            val outputStream = FileOutputStream(file)
            inputStream?.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }
            file.absolutePath
        } catch (e: Exception) {
            null
        }
    }
}
