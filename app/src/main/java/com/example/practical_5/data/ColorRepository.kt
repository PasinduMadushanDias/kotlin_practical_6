package com.example.practical_5.data

import androidx.lifecycle.LiveData

class ColorRepository(private val colorDao: ColorDao) {
    val allColors: LiveData<List<ColorEntity>> = colorDao.getAllColors()

    suspend fun insert(color: ColorEntity) {
        colorDao.insert(color)
    }

    suspend fun delete(color: ColorEntity) {
        colorDao.delete(color)
    }

    suspend fun getColorByName(name: String): ColorEntity? {
        return colorDao.getColorByName(name)
    }
}
