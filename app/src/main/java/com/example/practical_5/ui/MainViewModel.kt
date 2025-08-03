package com.example.practical_5.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.practical_5.data.ColorDatabase
import com.example.practical_5.data.ColorEntity
import com.example.practical_5.data.ColorRepository
import com.example.practical_5.utils.FileStorageManager
import com.example.practical_5.utils.PreferencesManager
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    // Part 1 - Shared Preferences
    private val preferencesManager = PreferencesManager(application)
    var userName by mutableStateOf(preferencesManager.getUserName())
        private set
    var isDarkTheme by mutableStateOf(preferencesManager.isDarkThemeEnabled())
        private set

    // Part 2 - File Storage
    private val fileManager = FileStorageManager(application)
    var userNote by mutableStateOf("")
        private set
    var noteContent by mutableStateOf("")
        private set
    var cacheMessage by mutableStateOf("")
        private set
    var cachedContent by mutableStateOf("")
        private set

    // Part 3 - Room Database
    private val repository: ColorRepository
    val allColors: LiveData<List<ColorEntity>>
    var colorName by mutableStateOf(preferencesManager.getLastColorName())
        private set
    var colorHex by mutableStateOf("")
        private set

    init {
        val colorDao = ColorDatabase.getDatabase(application).colorDao()
        repository = ColorRepository(colorDao)
        allColors = repository.allColors

        // Check for cached message on startup
        checkCachedMessage()
        // Load saved note
        loadSavedNote()
    }

    // Part 1 - Name and Theme Methods
    fun saveUserName(name: String) {
        userName = name
        preferencesManager.saveUserName(name)
    }

    fun updateUserNameInput(name: String) {
        userName = name
    }

    fun toggleTheme() {
        isDarkTheme = !isDarkTheme
        preferencesManager.saveThemePreference(isDarkTheme)
    }

    // Part 2 - File Storage Methods
    fun updateNoteInput(note: String) {
        userNote = note
    }

    fun saveNote() {
        if (userNote.isNotBlank()) {
            fileManager.saveNoteToInternalStorage(FileStorageManager.NOTE_FILE_NAME, userNote)
        }
    }

    fun loadSavedNote() {
        noteContent = fileManager.readNoteFromInternalStorage(FileStorageManager.NOTE_FILE_NAME)
    }

    fun updateCacheMessageInput(message: String) {
        cacheMessage = message
    }

    fun saveCacheMessage() {
        if (cacheMessage.isNotBlank()) {
            fileManager.saveMessageToCache(FileStorageManager.CACHE_FILE_NAME, cacheMessage)
        }
    }

    fun checkCachedMessage() {
        if (fileManager.cacheFileExists(FileStorageManager.CACHE_FILE_NAME)) {
            cachedContent = fileManager.readMessageFromCache(FileStorageManager.CACHE_FILE_NAME)
        }
    }

    // Part 3 - Room Database Methods
    fun updateColorNameInput(name: String) {
        colorName = name
    }

    fun updateColorHexInput(hex: String) {
        colorHex = hex
    }

    fun saveColor() {
        if (colorName.isNotBlank() && colorHex.isNotBlank()) {
            viewModelScope.launch {
                repository.insert(ColorEntity(colorName, colorHex))
                // Part 4 - Remember last color name
                preferencesManager.saveLastColorName(colorName)
            }
        }
    }

    fun deleteColor(name: String) {
        viewModelScope.launch {
            repository.getColorByName(name)?.let { color ->
                repository.delete(color)
            }
        }
    }
}
