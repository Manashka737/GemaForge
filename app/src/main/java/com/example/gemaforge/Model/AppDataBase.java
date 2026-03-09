package com.example.gemaforge.Model;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.example.gemaforge.Model.DataConverter;

@Database(entities = {Project.class}, version = 1)
@TypeConverters ({DataConverter.class})
public abstract class AppDataBase extends RoomDatabase {

    public abstract ProjectDao projectDao ();

    private static AppDataBase dataBase;

    public static AppDataBase getDataBase(Context context) {
        if  (dataBase == null)
        {
            synchronized (AppDataBase.class)  {
                if (dataBase == null)
                {
                    dataBase = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDataBase.class,"gameforge_database")
                            .build();
                }
            }
        }
        return dataBase;
    }
}
