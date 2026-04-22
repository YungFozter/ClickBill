package com.example.clickbill.viewmodel

import android.app.Application
import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.clickbill.data.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BackupViewModel(application: Application) : AndroidViewModel(application) {
    private val sharedPrefs = application.getSharedPreferences("clickbill_backup_prefs", Context.MODE_PRIVATE)

    var lastBackupDate by mutableStateOf(sharedPrefs.getString("last_backup_date", "Nunca") ?: "Nunca")
    var isBackupInProgress by mutableStateOf(false)
    var backupStatusMessage by mutableStateOf("")

    fun performExport(context: Context) {
        viewModelScope.launch {
            isBackupInProgress = true
            backupStatusMessage = "Cerrando base de datos para exportación segura..."
            
            try {
                withContext(Dispatchers.IO) {
                    val dbName = "clickbill_database"
                    val dbFile = context.getDatabasePath(dbName)
                    
                    // Asegurar que los cambios de WAL se escriban en el archivo principal
                    AppDatabase.getDatabase(context).close()
                    
                    if (dbFile.exists()) {
                        val sdf = SimpleDateFormat("yyyyMMdd_HHmm", Locale.getDefault())
                        val currentDate = sdf.format(Date())
                        val backupFileName = "ClickBill_Backup_$currentDate.db"

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                            val resolver = context.contentResolver
                            val contentValues = ContentValues().apply {
                                put(MediaStore.MediaColumns.DISPLAY_NAME, backupFileName)
                                put(MediaStore.MediaColumns.MIME_TYPE, "application/x-sqlite3")
                                put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/ClickBill")
                            }

                            val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
                            if (uri != null) {
                                resolver.openOutputStream(uri)?.use { outputStream ->
                                    FileInputStream(dbFile).use { inputStream ->
                                        inputStream.copyTo(outputStream)
                                    }
                                }
                                backupStatusMessage = "Copia guardada en Descargas/ClickBill"
                            } else {
                                throw Exception("No se pudo crear el archivo en Descargas")
                            }
                        } else {
                            // Para versiones anteriores a Android 10
                            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                            val clickBillDir = File(downloadsDir, "ClickBill")
                            if (!clickBillDir.exists()) clickBillDir.mkdirs()
                            
                            val targetFile = File(clickBillDir, backupFileName)
                            FileInputStream(dbFile).use { inputStream ->
                                FileOutputStream(targetFile).use { outputStream ->
                                    inputStream.copyTo(outputStream)
                                }
                            }
                            backupStatusMessage = "Copia guardada: ${targetFile.absolutePath}"
                        }

                        val displayDate = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
                        lastBackupDate = displayDate
                        sharedPrefs.edit().putString("last_backup_date", displayDate).apply()
                    } else {
                        backupStatusMessage = "Error: El archivo de base de datos no existe."
                    }
                }
            } catch (e: Exception) {
                backupStatusMessage = "Error al exportar: ${e.message}"
            } finally {
                isBackupInProgress = false
            }
        }
    }

    fun performImport(context: Context, uri: Uri) {
        viewModelScope.launch {
            isBackupInProgress = true
            backupStatusMessage = "Iniciando restauración..."
            
            try {
                withContext(Dispatchers.IO) {
                    val dbName = "clickbill_database"
                    val dbFile = context.getDatabasePath(dbName)
                    
                    // Cerrar instancia actual
                    AppDatabase.getDatabase(context).close()

                    context.contentResolver.openInputStream(uri)?.use { inputStream ->
                        FileOutputStream(dbFile).use { outputStream ->
                            inputStream.copyTo(outputStream)
                        }
                    }
                    
                    // También debemos borrar los archivos -wal y -shm si existen
                    File(dbFile.path + "-wal").delete()
                    File(dbFile.path + "-shm").delete()
                    
                    backupStatusMessage = "Restauración exitosa. La aplicación se reiniciará para aplicar los cambios."
                }
            } catch (e: Exception) {
                backupStatusMessage = "Error al importar: ${e.message}"
            } finally {
                isBackupInProgress = false
            }
        }
    }
}
