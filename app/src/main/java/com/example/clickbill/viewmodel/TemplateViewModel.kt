package com.example.clickbill.viewmodel

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class TemplateViewModel(application: Application) : AndroidViewModel(application) {
    companion object {
        const val PREFS_NAME = "clickbill_template_prefs"
        const val KEY_SELECTED_TEMPLATE = "selected_template"
        const val KEY_BANKING_INFO = "banking_info"
        const val KEY_TERMS_CONDITIONS = "terms_conditions"
        const val KEY_FOOTER_NOTE = "footer_note"
    }

    private val sharedPrefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var selectedTemplate by mutableStateOf(sharedPrefs.getString(KEY_SELECTED_TEMPLATE, "Classic") ?: "Classic")
    var bankingInfo by mutableStateOf(sharedPrefs.getString(KEY_BANKING_INFO, "") ?: "")
    var termsConditions by mutableStateOf(sharedPrefs.getString(KEY_TERMS_CONDITIONS, "") ?: "")
    var footerNote by mutableStateOf(sharedPrefs.getString(KEY_FOOTER_NOTE, "") ?: "")

    fun updateTemplateConfig(
        template: String,
        banking: String,
        terms: String,
        note: String
    ) {
        selectedTemplate = template
        bankingInfo = banking
        termsConditions = terms
        footerNote = note

        sharedPrefs.edit().apply {
            putString(KEY_SELECTED_TEMPLATE, template)
            putString(KEY_BANKING_INFO, banking)
            putString(KEY_TERMS_CONDITIONS, terms)
            putString(KEY_FOOTER_NOTE, note)
            apply()
        }
    }
}
