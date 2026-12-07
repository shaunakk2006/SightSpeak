package com.example.sightspeak

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

class Settings {
    //name of the file used to save preferences
    private val prefsName = "sightspeak_settings"

    //used to identify the saved settings
    private val themeKey = "dark_mode"
    private val fontKey = "font_size"

    //checks if users have selected dark  mode, default is in light mode
    fun isDarkMode(context: Context): Boolean {
        return context.getSharedPreferences(
            prefsName,
            Context.MODE_PRIVATE
        ).getBoolean(themeKey, false)
    }

    //saves users selected colour theme
    fun saveDarkMode(context: Context, enabled: Boolean) {
        context.getSharedPreferences(
            prefsName,
            Context.MODE_PRIVATE
        ).edit().putBoolean(themeKey, enabled).apply()
    }

    //gets the users selected font size, medium font is the default so far
    fun getFontSize(context: Context): String {
        return context.getSharedPreferences(
            prefsName,
            Context.MODE_PRIVATE
        ).getString(fontKey, "Medium") ?: "Medium"
    }

    //saves the selected font size
    fun saveFontSize(context: Context, size: String) {
        context.getSharedPreferences(
            prefsName,
            Context.MODE_PRIVATE
        ).edit().putString(fontKey, size).apply()
    }

    //applies the users selected colour theme
    fun applyTheme(context: Context) {
        val mode = if (isDarkMode(context)) {
            //applies dark mode
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            //applies light mode
            AppCompatDelegate.MODE_NIGHT_NO
        }
        //updates the app colour theme
        AppCompatDelegate.setDefaultNightMode(mode)
    }
}
