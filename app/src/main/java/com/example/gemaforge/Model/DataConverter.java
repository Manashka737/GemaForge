package com.example.gemaforge.Model;

import androidx.room.TypeConverter;
import java.time.LocalDate;
public class DataConverter {
    @TypeConverter
    public static LocalDate strToDate (String date) {
        return date == null ? null : LocalDate.parse(date);
    }
    @TypeConverter
    public static String dateToConvertStr (LocalDate date) {
        return date == null ? null : date.toString();
    }
}
