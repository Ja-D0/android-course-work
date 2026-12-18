package ru.coursework.library;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

import ru.coursework.library.data.Book;
import ru.coursework.library.data.Library;

public class MainActivity extends Activity {
    private static final String QUERY = "query";
    private Library library;
    private EditText input;
    private TextView status;
    private ListView list;
    private String submittedQuery;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        library = new Library(this);
        input = findViewById(R.id.query);
        status = findViewById(R.id.status);
        list = findViewById(R.id.books);

        findViewById(R.id.search).setOnClickListener(v -> search());
        input.setOnEditorActionListener((v, action, event) -> {
            if (action != EditorInfo.IME_ACTION_SEARCH) return false;
            search();
            return true;
        });
        load(state == null ? null : state.getString(QUERY));
    }

    private void search() {
        String query = input.getText().toString().trim();
        if (query.isEmpty()) {
            input.requestFocus();
            input.setError(getString(R.string.required));
            return;
        }
        getSystemService(InputMethodManager.class).hideSoftInputFromWindow(input.getWindowToken(), 0);
        load(query);
    }

    private void load(String query) {
        submittedQuery = query;
        status.setVisibility(View.VISIBLE);
        status.setText(R.string.loading);
        list.setVisibility(View.GONE);
        library.search(query, this::show);
    }

    private void show(List<Book> books, Library.Error error) {
        boolean empty = books == null || books.isEmpty();
        if (error != null) {
            status.setText(BookText.error(this, error, !empty));
        } else if (empty) {
            status.setText(R.string.empty);
        } else {
            status.setVisibility(View.GONE);
        }
        if (empty) return;

        List<String> rows = new ArrayList<>();
        for (Book book : books) {
            rows.add(getString(R.string.book, book.title, BookText.authors(this, book)));
        }
        list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows));
        list.setOnItemClickListener((parent, view, position, id) ->
                startActivity(new Intent(this, DetailActivity.class)
                        .putExtra(DetailActivity.ID, books.get(position).id)));
        list.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putString(QUERY, submittedQuery);
        super.onSaveInstanceState(state);
    }

    @Override
    protected void onDestroy() {
        library.close();
        super.onDestroy();
    }
}
