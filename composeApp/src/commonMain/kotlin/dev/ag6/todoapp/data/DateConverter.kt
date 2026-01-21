package dev.ag6.todoapp.data

import androidx.room.TypeConverter
import java.time.ZonedDateTime

object DateConverter {
    @TypeConverter
    @JvmStatic
    fun stringToDateTime(dateTimeString: String): ZonedDateTime {
        return ZonedDateTime.parse(dateTimeString)
    }

    @TypeConverter
    @JvmStatic
    fun dateTimeToString(dateTimeString: ZonedDateTime): String {
        return dateTimeString.toString()
    }
}