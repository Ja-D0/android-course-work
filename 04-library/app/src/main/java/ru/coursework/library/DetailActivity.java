package ru.coursework.library;

import android.app.Activity;
import android.os.Bundle;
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
        TextView card = findViewById(R.id.card);
        int id = getIntent().getIntExtra(ID, 0);
        if (id <= 0) {
            card.setText(R.string.invalid);
            return;
        }

        library = new Library(this);
        library.detail(id, (book, error) -> card.setText(formatCard(book, error)));
    }

    private String formatCard(Book book, Library.Error error) {
        String warning = error == null ? "" : BookText.error(this, error, book != null);
        if (book == null) {
            return warning;
        }

        String details = getString(R.string.card, book.title, BookText.authors(this, book),
                book.id, book.downloads);
        return warning.isEmpty() ? details : warning + "\n\n" + details;
    }

    @Override
    protected void onDestroy() {
        if (library != null) library.close();
        super.onDestroy();
    }
}
