package ru.coursework.personal.data;

import androidx.room.Entity;
import androidx.room.Ignore;

@Entity
public class Favorite extends Book {
    public Favorite(int id, String title, String authors, int downloads, int position) {
        super(id, title, authors, downloads, position);
    }

    @Ignore
    Favorite(Book book) {
        this(book.id, book.title, book.authors, book.downloads, book.position);
    }
}
