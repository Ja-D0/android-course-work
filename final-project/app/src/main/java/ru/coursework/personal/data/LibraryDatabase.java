package ru.coursework.personal.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Book.class, Favorite.class}, version = 1, exportSchema = false)
public abstract class LibraryDatabase extends RoomDatabase {
    private static LibraryDatabase instance;

    public static synchronized LibraryDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    LibraryDatabase.class, "library.db").build();
        }
        return instance;
    }

    public abstract BookDao books();
}
