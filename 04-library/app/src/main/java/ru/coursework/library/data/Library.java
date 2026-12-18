package ru.coursework.library.data;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.google.gson.JsonParseException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Call;
import retrofit2.HttpException;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class Library {
    public enum Error { NETWORK, HTTP, DATA, STORAGE }

    public interface Callback<T> {
        void show(T value, Error error);
    }

    private static final LibraryApi API = new Retrofit.Builder()
            .baseUrl("https://gutendex.com/")
            .client(new OkHttpClient.Builder().callTimeout(30, TimeUnit.SECONDS).build())
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(LibraryApi.class);

    private final BookDao cache;
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private Call<?> current;

    public Library(Context context) {
        cache = LibraryDatabase.getInstance(context).books();
    }

    public void search(String query, Callback<List<Book>> callback) {
        Call<LibraryApi.Page> call = API.list(query);
        start(call, callback, () -> {
            LibraryApi.Page page = fetch(call);
            if (page.results == null) throw new JsonParseException("Missing results");

            List<Book> books = new ArrayList<>();
            for (LibraryApi.Item item : page.results) {
                books.add(item.toBook(books.size()));
            }
            if (!call.isCanceled()) cache.replace(books);
            return books;
        }, cache::all);
    }

    public void detail(int id, Callback<Book> callback) {
        Call<LibraryApi.Item> call = API.detail(id);
        start(call, callback, () -> fetch(call).toBook(0), () -> cache.find(id));
    }

    private static <T> T fetch(Call<T> call) throws IOException {
        Response<T> response = call.execute();
        if (!response.isSuccessful()) throw new HttpException(response);
        if (response.body() == null) throw new JsonParseException("Missing body");
        return response.body();
    }

    private interface Cached<T> {
        T call();
    }

    private interface Load<T> {
        T run() throws IOException;
    }

    private <T> void start(Call<?> call, Callback<T> callback, Load<T> load,
                           Cached<T> fallback) {
        if (current != null) {
            current.cancel();
        }
        current = call;

        worker.execute(() -> {
            try {
                loadWithFallback(call, callback, load, fallback);
            } catch (SQLiteException e) {
                Log.e("Library", "Cannot access local books", e);
                deliver(call, callback, null, Error.STORAGE);
            }
        });
    }

    private <T> void loadWithFallback(Call<?> call, Callback<T> callback,
                                      Load<T> load, Cached<T> fallback) {
        try {
            deliver(call, callback, load.run(), null);
        } catch (IOException | HttpException | JsonParseException e) {
            if (call.isCanceled()) {
                return;
            }

            Error error = classifyError(e);
            deliver(call, callback, fallback.call(), error);
        }
    }

    private static Error classifyError(Exception exception) {
        if (exception instanceof HttpException) {
            return Error.HTTP;
        }
        if (exception instanceof IOException) {
            return Error.NETWORK;
        }
        return Error.DATA;
    }

    private <T> void deliver(Call<?> call, Callback<T> callback, T value, Error error) {
        main.post(() -> {
            if (current == call) callback.show(value, error);
        });
    }

    public void close() {
        if (current != null) current.cancel();
        current = null;
        worker.shutdown();
    }
}
