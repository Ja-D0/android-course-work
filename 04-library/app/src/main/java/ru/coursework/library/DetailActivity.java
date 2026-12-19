package ru.coursework.library;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import ru.coursework.library.data.Book;
import ru.coursework.library.data.Library;
import ru.coursework.library.databinding.ActivityDetailBinding;

public class DetailActivity extends Activity {
    static final String ID = "book_id";
    private Library library;
    private ActivityDetailBinding binding;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        int id = getIntent().getIntExtra(ID, 0);
        if (id <= 0) {
            showWarning(getString(R.string.invalid));
            return;
        }

        library = new Library(this);
        library.detail(id, this::showBook);
    }

    private void showWarning(String message) {
        binding.loading.getRoot().setVisibility(View.GONE);
        binding.status.setText(message);
        binding.status.setVisibility(View.VISIBLE);
    }

    private void showBook(Book book, Library.Error error) {
        if (error != null) {
            showWarning(BookText.error(this, error, book != null));
        }
        if (book == null) return;

        binding.loading.getRoot().setVisibility(View.GONE);
        BookView.bind(binding.cover, binding.title, binding.authors, book);
        binding.number.setText(getString(R.string.number, book.id));
        binding.downloads.setText(getString(R.string.number, book.downloads));
        binding.card.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        if (library != null) library.close();
        super.onDestroy();
    }
}
