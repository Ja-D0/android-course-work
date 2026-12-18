package ru.coursework.library;

import android.content.Context;

import ru.coursework.library.data.Book;
import ru.coursework.library.data.Library;

final class BookText {
    static String authors(Context context, Book book) {
        return book.authors.isEmpty() ? context.getString(R.string.unknown) : book.authors;
    }

    static String error(Context context, Library.Error error, boolean cached) {
        if (error == Library.Error.STORAGE) return context.getString(R.string.storage_error);
        int reason = switch (error) {
            case NETWORK -> R.string.network;
            case HTTP -> R.string.http_error;
            default -> R.string.invalid;
        };
        return context.getString(cached ? R.string.cached : R.string.no_cache,
                context.getString(reason));
    }
}
