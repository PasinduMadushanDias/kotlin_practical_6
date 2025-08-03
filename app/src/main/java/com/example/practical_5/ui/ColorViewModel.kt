package com.example.practical_5.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.practical_5.data.ColorDatabase
import com.example.practical_5.data.ColorEntity
import com.example.practical_5.data.ColorRepository
import kotlinx.coroutines.launch

class ColorViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ColorRepository
    val allColors: LiveData<List<ColorEntity>>

    init {
        val colorDao = ColorDatabase.getDatabase(application).colorDao()
        repository = ColorRepository(colorDao)
        allColors = repository.allColors
    }

    fun insertColor(name: String, hexValue: String) {
        viewModelScope.launch {
            repository.insert(ColorEntity(name, hexValue))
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
