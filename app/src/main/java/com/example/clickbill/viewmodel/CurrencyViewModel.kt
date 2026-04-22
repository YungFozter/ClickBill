package com.example.clickbill.viewmodel

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class CurrencyViewModel(application: Application) : AndroidViewModel(application) {
    companion object {
        const val PREFS_NAME = "clickbill_currency_prefs"
        const val KEY_CURRENCY_SYMBOL = "currency_symbol"
        const val KEY_CURRENCY_CODE = "currency_code"
        const val KEY_THOUSANDS_SEPARATOR = "thousands_separator"
        const val KEY_DEFAULT_TAX = "default_tax"
    }

    private val sharedPrefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var currencySymbol by mutableStateOf(sharedPrefs.getString(KEY_CURRENCY_SYMBOL, "$") ?: "$")
    var currencyCode by mutableStateOf(sharedPrefs.getString(KEY_CURRENCY_CODE, "USD") ?: "USD")
    var thousandsSeparator by mutableStateOf(sharedPrefs.getString(KEY_THOUSANDS_SEPARATOR, ",") ?: ",")
    var defaultTax by mutableStateOf(sharedPrefs.getFloat(KEY_DEFAULT_TAX, 19f))

    fun updateCurrencyConfig(
        symbol: String,
        code: String,
        separator: String,
        tax: Float
    ) {
        currencySymbol = symbol
        currencyCode = code
        thousandsSeparator = separator
        defaultTax = tax

        sharedPrefs.edit().apply {
            putString(KEY_CURRENCY_SYMBOL, symbol)
            putString(KEY_CURRENCY_CODE, code)
            putString(KEY_THOUSANDS_SEPARATOR, separator)
            putFloat(KEY_DEFAULT_TAX, tax)
            apply()
        }
    }
}
