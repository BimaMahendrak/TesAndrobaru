package com.example.tesandrobaru.data.entity

import android.R
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class LocationEntity (
    @PrimaryKey(autoGenerate = true) var id: Int? =null,
    @ColumnInfo(name = "Lokasi") val lokasi: String?,
    @ColumnInfo(name = "latitude") val latitude: String?,
    @ColumnInfo(name = "longitude") val longitude: String?
)
