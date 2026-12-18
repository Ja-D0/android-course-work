package ru.coursework.library;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import ru.coursework.library.data.Book;
import ru.coursework.library.data.Library;

public class DetailActivity extends Activity {
    static final String ID = "book_id";
    private Library library;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_detail);
        int id = getIntent().getIntExtra(ID, 0);
        if (id <= 0) {
            showWarning(getString(R.string.invalid));
            return;
        }

        library = new Library(this);
        library.detail(id, this::showBook);
    }

    private void showWarning(String message) {
        findViewById(R.id.loading).setVisibility(View.GONE);
        TextView status = findViewById(R.id.status);
        status.setText(message);
        status.setVisibility(View.VISIBLE);
    }

    private void showBook(Book book, Library.Error error) {
        if (error != null) {
            showWarning(BookText.error(this, error, book != null));
        }
        if (book == null) return;

        findViewById(R.id.loading).setVisibility(View.GONE);
        View card = findViewById(R.id.card);
        BookView.bind(card, book);
        TextView number = findViewById(R.id.number);
        TextView downloads = findViewById(R.id.downloads);
        number.setText(getString(R.string.number, book.id));
        downloads.setText(getString(R.string.number, book.downloads));
        card.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        if (library != null) library.close();
        super.onDestroy();
    }
}
