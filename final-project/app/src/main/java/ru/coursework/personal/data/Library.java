package ru.coursework.personal.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.gson.JsonParseException;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class Library {
    private static final String NAME = "reader";
    private static final Executor WRITER = Executors.newSingleThreadExecutor();
    private static final CatalogApi API = new Retrofit.Builder()
            .baseUrl("https://gutendex.com/")
            .client(new OkHttpClient.Builder().callTimeout(20, TimeUnit.SECONDS).build())
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(CatalogApi.class);

    private final BookDao dao;
    private final SharedPreferences preferences;

    public Library(Context context) {
        dao = LibraryDatabase.getInstance(context).books();
        preferences = context.getSharedPreferences("settings", Context.MODE_PRIVATE);
    }

    public String readerName() {
        return preferences.getString(NAME, "");
    }

    public void saveName(String name) {
        preferences.edit().putString(NAME, name).apply();
    }

    public Catalog loadCatalog() {
        try {
            Response<CatalogApi.Page> response = API.books().execute();
            if (!response.isSuccessful()) return cached(Catalog.Error.SERVER);
            if (response.body() == null) return cached(Catalog.Error.FORMAT);

            List<Book> books = response.body().toBooks();
            try {
                dao.replaceCache(books);
                return new Catalog(books, null);
            } catch (SQLiteException e) {
                Log.e("Library", "Cannot save catalog", e);
                return new Catalog(books, Catalog.Error.STORAGE);
            }
        } catch (IOException e) {
            return cached(Catalog.Error.NETWORK);
        } catch (JsonParseException e) {
            return cached(Catalog.Error.FORMAT);
        }
    }

    private Catalog cached(Catalog.Error error) {
        try {
            return new Catalog(dao.cachedBooks(), error);
        } catch (SQLiteException e) {
            Log.e("Library", "Cannot read catalog", e);
            return new Catalog(Collections.emptyList(), Catalog.Error.STORAGE);
        }
    }

    public LiveData<List<Book>> favorites() {
        return dao.favorites();
    }

    public LiveData<Boolean> isFavorite(int id) {
        return dao.isFavorite(id);
    }

    public LiveData<Boolean> setFavorite(Book book, boolean selected) {
        MutableLiveData<Boolean> saved = new MutableLiveData<>();
        WRITER.execute(() -> {
            try {
                if (selected) dao.add(new Favorite(book));
                else dao.remove(book.id);
                saved.postValue(true);
            } catch (SQLiteException e) {
                Log.e("Library", "Cannot change favorite", e);
                saved.postValue(false);
            }
        });
        return saved;
    }
}
