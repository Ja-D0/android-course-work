package ru.coursework.library.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import java.util.List;

@Dao
interface BookDao {
    @Query("SELECT * FROM Book ORDER BY position")
    List<Book> all();

    @Query("SELECT * FROM Book WHERE id = :id")
    Book find(int id);

    @Query("DELETE FROM Book")
    void clear();

    @Insert
    void insert(List<Book> books);

    @Transaction
    default void replace(List<Book> books) {
        clear();
        insert(books);
    }
}
