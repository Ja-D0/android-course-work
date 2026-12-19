package ru.coursework.personal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.ComponentActivity;
import androidx.core.content.IntentCompat;
import androidx.lifecycle.LiveData;

import ru.coursework.personal.data.Book;
import ru.coursework.personal.data.Library;
import ru.coursework.personal.databinding.ActivityDetailBinding;

public class DetailActivity extends ComponentActivity {
    private static final String BOOK = "book";

    static void open(Context context, Book book) {
        context.startActivity(new Intent(context, DetailActivity.class).putExtra(BOOK, book));
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        Book book = IntentCompat.getSerializableExtra(getIntent(), BOOK, Book.class);
        if (book == null) {
            finish();
            return;
        }

        ActivityDetailBinding binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.back.setOnClickListener(view -> finish());
        binding.title.setText(book.title);
        binding.authors.setText(book.authors.isEmpty() ? getString(R.string.unknown_author) : book.authors);
        binding.downloads.setText(getString(R.string.downloads, book.downloads));
        setupFavorite(book, binding.favorite);
    }

    private void setupFavorite(Book book, Button button) {
        Library library = new Library(this);
        library.isFavorite(book.id).observe(this, selected -> {
            button.setEnabled(true);
            button.setText(selected ? R.string.remove : R.string.add);
            button.setOnClickListener(view -> changeFavorite(library, book, button, !selected));
        });
    }

    private void changeFavorite(Library library, Book book, Button button, boolean selected) {
        button.setEnabled(false);
        LiveData<Boolean> result = library.setFavorite(book, selected);
        result.observe(this, saved -> {
            result.removeObservers(this);
            if (!saved) {
                button.setEnabled(true);
                Toast.makeText(this, R.string.storage_error, Toast.LENGTH_LONG).show();
            }
        });
    }
}
