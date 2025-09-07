package com.blackhito.data.dataSource.room

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    @TypeConverter
    fun fromAttachments(list: List<String>): String =
        Gson().toJson(list)

    @TypeConverter
    fun toAttachments(json: String): List<String> =
        Gson().fromJson(json, object : TypeToken<List<String>>() {}.type)
}
