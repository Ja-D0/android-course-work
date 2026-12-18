package ru.coursework.library.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Book {
    @PrimaryKey public final int id;
    public final String title;
    public final String authors;
    public final int downloads;
    public final int position;

    public Book(int id, String title, String authors, int downloads, int position) {
        this.id = id;
        this.title = title;
        this.authors = authors;
        this.downloads = downloads;
        this.position = position;
    }
}
