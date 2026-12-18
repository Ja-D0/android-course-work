package ru.coursework.personal.data;

import java.util.List;

public final class Catalog {
    public enum Error { NETWORK, SERVER, FORMAT, STORAGE }

    public final List<Book> books;
    public final Error error;

    Catalog(List<Book> books, Error error) {
        this.books = books;
        this.error = error;
    }
}
