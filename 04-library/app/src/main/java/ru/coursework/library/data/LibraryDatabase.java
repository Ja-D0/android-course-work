package ru.coursework.library.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = Book.class, version = 1, exportSchema = false)
abstract class LibraryDatabase extends RoomDatabase {
    private static LibraryDatabase instance;

    static synchronized LibraryDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    LibraryDatabase.class, "library.db").build();
        }
        return instance;
    }

    abstract BookDao books();
}
