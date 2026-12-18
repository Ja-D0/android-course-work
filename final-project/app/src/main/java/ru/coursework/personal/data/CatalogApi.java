package ru.coursework.personal.data;

import com.google.gson.JsonParseException;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

interface CatalogApi {
    @GET("books/?languages=ru")
    Call<Page> books();

    class Page {
        List<Entry> results;

        List<Book> toBooks() {
            if (results == null) throw new JsonParseException("Missing results");

            List<Book> books = new ArrayList<>();
            for (Entry entry : results) {
                if (entry == null || entry.id <= 0 || entry.title == null || entry.title.trim().isEmpty()) {
                    throw new JsonParseException("Invalid book");
                }
                books.add(new Book(entry.id, entry.title, entry.authorNames(),
                        entry.download_count, books.size()));
            }
            return books;
        }
    }

    class Entry {
        int id;
        String title;
        List<Author> authors;
        int download_count;

        String authorNames() {
            StringBuilder names = new StringBuilder();
            if (authors == null) return "";
            for (Author author : authors) {
                if (author == null || author.name == null) continue;
                if (names.length() > 0) names.append(", ");
                names.append(author.name);
            }
            return names.toString();
        }
    }

    class Author {
        String name;
    }
}
