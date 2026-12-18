package ru.coursework.personal.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;

import java.util.List;

@Dao
public interface BookDao {
    @Query("SELECT * FROM Book ORDER BY position")
    List<Book> cachedBooks();

    @Query("DELETE FROM Book")
    void clearCache();

    @Insert
    void insertBooks(List<Book> books);

    @Transaction
    default void replaceCache(List<Book> books) {
        clearCache();
        insertBooks(books);
    }

    @Query("SELECT * FROM Favorite ORDER BY title")
    LiveData<List<Book>> favorites();

    @Query("SELECT EXISTS(SELECT 1 FROM Favorite WHERE id = :id)")
    LiveData<Boolean> isFavorite(int id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void add(Favorite favorite);

    @Query("DELETE FROM Favorite WHERE id = :id")
    void remove(int id);
}
