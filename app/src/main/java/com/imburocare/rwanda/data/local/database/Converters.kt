package com.imburocare.rwanda.data.local.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.imburocare.rwanda.data.model.SeverityLevel
import java.util.*

class Converters {
    
    private val gson = Gson()
    
    @TypeConverter
    fun fromList(value: List<String>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toList(value: String): List<String> {
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, type)
    }
    
    @TypeConverter
    fun fromDate(date: Date): Long {
        return date.time
    }
    
    @TypeConverter
    fun toDate(timestamp: Long): Date {
        return Date(timestamp)
    }
    
    @TypeConverter
    fun fromSeverityLevel(severity: SeverityLevel): String {
        return severity.name
    }
    
    @TypeConverter
    fun toSeverityLevel(severity: String): SeverityLevel {
        return SeverityLevel.valueOf(severity)
    }
}