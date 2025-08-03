package com.example.practical_5.utils

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("app_preferences", Context.MODE_PRIVATE)

    // Part 1B - Save user name
    fun saveUserName(name: String) {
        sharedPreferences.edit().putString(KEY_USER_NAME, name).apply()
    }

    // Part 1C - Get saved user name
    fun getUserName(): String {
        return sharedPreferences.getString(KEY_USER_NAME, "") ?: ""
    }

    // Part 1D, 1E - Save and get theme preference
    fun saveThemePreference(isDarkTheme: Boolean) {
        sharedPreferences.edit().putBoolean(KEY_DARK_THEME, isDarkTheme).apply()
    }

    fun isDarkThemeEnabled(): Boolean {
        return sharedPreferences.getBoolean(KEY_DARK_THEME, false)
    }

    // Part 4B - Save and get last color name
    fun saveLastColorName(colorName: String) {
        sharedPreferences.edit().putString(KEY_LAST_COLOR_NAME, colorName).apply()
    }

    fun getLastColorName(): String {
        return sharedPreferences.getString(KEY_LAST_COLOR_NAME, "") ?: ""
    }

    companion object {
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_DARK_THEME = "dark_theme"
        private const val KEY_LAST_COLOR_NAME = "last_color_name"
    }
}
