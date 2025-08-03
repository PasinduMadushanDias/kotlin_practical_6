package com.example.practical_5.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface ColorDao {
    @Query("SELECT * FROM colors ORDER BY name ASC")
    fun getAllColors(): LiveData<List<ColorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(color: ColorEntity)

    @Delete
    suspend fun delete(color: ColorEntity)

    @Query("SELECT * FROM colors WHERE name = :name LIMIT 1")
    suspend fun getColorByName(name: String): ColorEntity?
}
