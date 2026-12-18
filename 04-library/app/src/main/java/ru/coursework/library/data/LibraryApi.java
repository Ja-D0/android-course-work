package ru.coursework.library.data;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

interface LibraryApi {
    @GET("books/")
    Call<Page> list(@Query("search") String query);

    @GET("books/{id}/")
    Call<Item> detail(@Path("id") int id);

    class Page {
        List<Item> results;
    }

    class Author {
        String name;
    }

    class Item {
        int id;
        String title;
        List<Author> authors;
        int download_count;

        Book toBook(int position) {
            if (id <= 0 || title == null) {
                throw new com.google.gson.JsonParseException("Missing book id or title");
            }
            StringBuilder names = new StringBuilder();
            if (authors != null) {
                for (Author author : authors) {
                    if (names.length() > 0) names.append(", ");
                    names.append(author.name);
                }
            }
            return new Book(id, title, names.toString(), download_count, position);
        }
    }
}
