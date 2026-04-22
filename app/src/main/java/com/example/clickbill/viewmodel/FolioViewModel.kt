package com.example.clickbill.viewmodel

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class FolioViewModel(application: Application) : AndroidViewModel(application) {
    private val sharedPrefs = application.getSharedPreferences("clickbill_prefs", Context.MODE_PRIVATE)

    // Invoice State
    var invPrefix by mutableStateOf(sharedPrefs.getString("inv_prefix", "") ?: "")
    var invNumber by mutableStateOf(sharedPrefs.getString("inv_number", "1") ?: "1")
    var invZeroFill by mutableStateOf(sharedPrefs.getInt("inv_zerofill", 1))
    var invLegalActive by mutableStateOf(sharedPrefs.getBoolean("inv_legal_active", false))
    var invResNumber by mutableStateOf(sharedPrefs.getString("inv_res_number", "") ?: "")
    var invResDate by mutableStateOf(sharedPrefs.getString("inv_res_date", "") ?: "")
    var invRangeFrom by mutableStateOf(sharedPrefs.getString("inv_range_from", "") ?: "")
    var invRangeTo by mutableStateOf(sharedPrefs.getString("inv_range_to", "") ?: "")

    // Reset settings
    var invAutoResetAnnual by mutableStateOf(sharedPrefs.getBoolean("inv_auto_reset_annual", false))
    private var invLastResetYear by mutableStateOf(sharedPrefs.getInt("inv_last_reset_year", -1))

    // Quote State
    var quoPrefix by mutableStateOf(sharedPrefs.getString("quo_prefix", "") ?: "")
    var quoNumber by mutableStateOf(sharedPrefs.getString("quo_number", "1") ?: "1")
    var quoZeroFill by mutableStateOf(sharedPrefs.getInt("quo_zerofill", 1))
    var quoLegalActive by mutableStateOf(sharedPrefs.getBoolean("quo_legal_active", false))
    var quoResNumber by mutableStateOf(sharedPrefs.getString("quo_res_number", "") ?: "")
    var quoResDate by mutableStateOf(sharedPrefs.getString("quo_res_date", "") ?: "")
    var quoRangeFrom by mutableStateOf(sharedPrefs.getString("quo_range_from", "") ?: "")
    var quoRangeTo by mutableStateOf(sharedPrefs.getString("quo_range_to", "") ?: "")

    // Reset settings
    var quoAutoResetAnnual by mutableStateOf(sharedPrefs.getBoolean("quo_auto_reset_annual", false))
    private var quoLastResetYear by mutableStateOf(sharedPrefs.getInt("quo_last_reset_year", -1))

    // Alerts
    var invRangeAlert by mutableStateOf(false)
    var quoRangeAlert by mutableStateOf(false)

    init {
        checkAnnualReset()
        checkRangeAlerts(true)
        checkRangeAlerts(false)
    }

    private fun checkAnnualReset() {
        val currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)
        
        if (invAutoResetAnnual && invLastResetYear != -1 && invLastResetYear < currentYear) {
            resetFolio(true)
        }
        if (quoAutoResetAnnual && quoLastResetYear != -1 && quoLastResetYear < currentYear) {
            resetFolio(false)
        }
        
        // Actualizar el año del último chequeo/reinicio
        sharedPrefs.edit().apply {
            putInt("inv_last_reset_year", currentYear)
            putInt("quo_last_reset_year", currentYear)
            apply()
        }
        invLastResetYear = currentYear
        quoLastResetYear = currentYear
    }

    fun resetFolio(isInvoice: Boolean) {
        val keyPrefix = if (isInvoice) "inv" else "quo"
        val resetValue = "1"
        
        sharedPrefs.edit().putString("${keyPrefix}_number", resetValue).apply()
        
        if (isInvoice) {
            invNumber = resetValue
        } else {
            quoNumber = resetValue
        }
        checkRangeAlerts(isInvoice)
    }

    fun setAutoResetAnnual(isInvoice: Boolean, enabled: Boolean) {
        val keyPrefix = if (isInvoice) "inv" else "quo"
        sharedPrefs.edit().putBoolean("${keyPrefix}_auto_reset_annual", enabled).apply()
        if (isInvoice) invAutoResetAnnual = enabled else quoAutoResetAnnual = enabled
    }

    fun checkRangeAlerts(isInvoice: Boolean) {
        val active = if (isInvoice) invLegalActive else quoLegalActive
        if (!active) {
            if (isInvoice) invRangeAlert = false else quoRangeAlert = false
            return
        }

        val currentStr = if (isInvoice) invNumber else quoNumber
        val rangeToStr = if (isInvoice) invRangeTo else quoRangeTo
        val rangeFromStr = if (isInvoice) invRangeFrom else quoRangeFrom

        val current = currentStr.toLongOrNull() ?: 0L
        val from = rangeFromStr.toLongOrNull() ?: 0L
        val to = rangeToStr.toLongOrNull() ?: 0L

        if (to > from) {
            val total = to - from
            val used = current - from
            val isAlert = used.toDouble() / total.toDouble() >= 0.9
            if (isInvoice) invRangeAlert = isAlert else quoRangeAlert = isAlert
        } else {
            if (isInvoice) invRangeAlert = false else quoRangeAlert = false
        }
    }

    fun updateFolioConfig(
        isInvoice: Boolean,
        prefixValue: String,
        numberValue: String,
        zeroFillValue: Int,
        legalActive: Boolean,
        resNumber: String,
        resDate: String,
        rangeFrom: String,
        rangeTo: String
    ) {
        val keyPrefix = if (isInvoice) "inv" else "quo"
        
        sharedPrefs.edit().apply {
            putString("${keyPrefix}_prefix", prefixValue)
            putString("${keyPrefix}_number", numberValue)
            putInt("${keyPrefix}_zerofill", zeroFillValue)
            putBoolean("${keyPrefix}_legal_active", legalActive)
            putString("${keyPrefix}_res_number", resNumber)
            putString("${keyPrefix}_res_date", resDate)
            putString("${keyPrefix}_range_from", rangeFrom)
            putString("${keyPrefix}_range_to", rangeTo)
            apply()
        }

        if (isInvoice) {
            invPrefix = prefixValue
            invNumber = numberValue
            invZeroFill = zeroFillValue
            invLegalActive = legalActive
            invResNumber = resNumber
            invResDate = resDate
            invRangeFrom = rangeFrom
            invRangeTo = rangeTo
        } else {
            quoPrefix = prefixValue
            quoNumber = numberValue
            quoZeroFill = zeroFillValue
            quoLegalActive = legalActive
            quoResNumber = resNumber
            quoResDate = resDate
            quoRangeFrom = rangeFrom
            quoRangeTo = rangeTo
        }
        checkRangeAlerts(isInvoice)
    }

    fun incrementFolio(isInvoice: Boolean) {
        val keyPrefix = if (isInvoice) "inv" else "quo"
        val currentStr = if (isInvoice) invNumber else quoNumber
        val currentInt = currentStr.toLongOrNull() ?: 1L
        val nextInt = currentInt + 1
        val nextStr = nextInt.toString()

        sharedPrefs.edit().putString("${keyPrefix}_number", nextStr).apply()

        if (isInvoice) {
            invNumber = nextStr
        } else {
            quoNumber = nextStr
        }
        checkRangeAlerts(isInvoice)
    }

    fun getFormattedFolio(isInvoice: Boolean): String {
        val prefix = if (isInvoice) invPrefix else quoPrefix
        val number = if (isInvoice) invNumber else quoNumber
        val zeroFill = if (isInvoice) invZeroFill else quoZeroFill
        
        val numberPart = number.padStart(zeroFill, '0')
        return if (prefix.isNotEmpty()) "$prefix-$numberPart" else numberPart
    }
}
