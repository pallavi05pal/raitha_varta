package com.example.raitha_varta.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
fun stringResourceLocalized(id: Int, isEnglish: Boolean): String {
    val context = LocalContext.current
    return remember(id, isEnglish) {
        val locale = if (isEnglish) java.util.Locale.ENGLISH else java.util.Locale("kn")
        val config = android.content.res.Configuration(context.resources.configuration)
        config.setLocale(locale)
        context.createConfigurationContext(config).resources.getString(id)
    }
}
