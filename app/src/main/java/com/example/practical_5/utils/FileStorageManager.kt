package com.example.practical_5.utils

import android.content.Context
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException

class FileStorageManager(private val context: Context) {

    // Part 2B - Save note to internal storage (filesDir)
    fun saveNoteToInternalStorage(fileName: String, content: String): Boolean {
        return try {
            val file = File(context.filesDir, fileName)
            FileOutputStream(file).use {
                it.write(content.toByteArray())
            }
            true
        } catch (e: IOException) {
            e.printStackTrace()
            false
        }
    }

    // Part 2C - Read note from internal storage
    fun readNoteFromInternalStorage(fileName: String): String {
        return try {
            val file = File(context.filesDir, fileName)
            if (!file.exists()) return ""

            FileInputStream(file).use { inputStream ->
                val bytes = ByteArray(inputStream.available())
                inputStream.read(bytes)
                String(bytes)
            }
        } catch (e: IOException) {
            e.printStackTrace()
            ""
        }
    }

    // Part 2D - Save message to cache
    fun saveMessageToCache(fileName: String, content: String): Boolean {
        return try {
            val file = File(context.cacheDir, fileName)
            FileOutputStream(file).use {
                it.write(content.toByteArray())
            }
            true
        } catch (e: IOException) {
            e.printStackTrace()
            false
        }
    }

    // Part 2E - Check if cache file exists and read its contents
    fun readMessageFromCache(fileName: String): String {
        return try {
            val file = File(context.cacheDir, fileName)
            if (!file.exists()) return ""

            FileInputStream(file).use { inputStream ->
                val bytes = ByteArray(inputStream.available())
                inputStream.read(bytes)
                String(bytes)
            }
        } catch (e: IOException) {
            e.printStackTrace()
            ""
        }
    }

    fun cacheFileExists(fileName: String): Boolean {
        val file = File(context.cacheDir, fileName)
        return file.exists()
    }

    companion object {
        const val NOTE_FILE_NAME = "user_note.txt"
        const val CACHE_FILE_NAME = "cached_message.txt"
    }
}
