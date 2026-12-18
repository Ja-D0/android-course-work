package ru.coursework.notes;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

final class NoteStore {
    private static final String NEWEST_FIRST = "newest_first";
    private final ExecutorService writer = Executors.newSingleThreadExecutor();
    private final SharedPreferences preferences;
    private final NoteDao dao;
    final LiveData<List<Note>> notes;

    NoteStore(Context context) {
        dao = NotesDatabase.getInstance(context).notes();
        notes = dao.observeAll();
        preferences = context.getSharedPreferences("settings", Context.MODE_PRIVATE);
    }

    boolean newestFirst() {
        return preferences.getBoolean(NEWEST_FIRST, true);
    }

    void setNewestFirst(boolean enabled) {
        preferences.edit().putBoolean(NEWEST_FIRST, enabled).apply();
    }

    LiveData<Boolean> save(long id, String title, String body) {
        return write(() -> {
            if (id == 0) {
                dao.insert(new Note(title, body, System.currentTimeMillis()));
            } else {
                dao.update(id, title, body);
            }
        });
    }

    LiveData<Boolean> delete(long id) {
        return write(() -> dao.delete(id));
    }

    private LiveData<Boolean> write(Runnable operation) {
        MutableLiveData<Boolean> result = new MutableLiveData<>();
        writer.execute(() -> {
            try {
                operation.run();
                result.postValue(true);
            } catch (SQLiteException error) {
                Log.e("NoteStore", "Database write failed", error);
                result.postValue(false);
            }
        });
        return result;
    }

    void close() {
        writer.shutdown();
    }
}
