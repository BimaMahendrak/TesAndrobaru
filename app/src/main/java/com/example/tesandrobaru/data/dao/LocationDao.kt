package com.example.tesandrobaru.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.tesandrobaru.data.entity.LocationEntity

@Dao
interface LocationDao {
    @Query("SELECT * FROM LocationEntity")
    fun getAll(): List<LocationEntity>

    @Query("SELECT * FROM LocationEntity WHERE id IN (:userIds)")
    fun loadAllByIds(userIds: IntArray): List<LocationEntity>

    @Insert
    fun insertAll(vararg locations: LocationEntity)

    @Delete
    fun delete(user: LocationEntity)
}