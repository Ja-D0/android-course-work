package ru.coursework.notes;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NoteDao {
    @Query("SELECT * FROM Note ORDER BY createdAt DESC, id DESC")
    LiveData<List<Note>> observeAll();

    @Insert
    void insert(Note note);

    @Query("UPDATE Note SET title = :title, body = :body WHERE id = :id")
    void update(long id, String title, String body);

    @Query("DELETE FROM Note WHERE id = :id")
    void delete(long id);
}
