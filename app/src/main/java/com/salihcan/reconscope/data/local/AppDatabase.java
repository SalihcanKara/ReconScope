package com.salihcan.reconscope.data.local;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {SearchEntity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract SearchDao searchDao();

    private static AppDatabase INSTANCE;

    // Tek bir veri tabani ornegi (singleton)
    public static AppDatabase get(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "reconscope.db"
            ).build();
        }
        return INSTANCE;
    }
}