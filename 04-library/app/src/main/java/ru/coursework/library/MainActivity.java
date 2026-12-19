package ru.coursework.library;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;

import java.util.List;

import ru.coursework.library.data.Book;
import ru.coursework.library.data.Library;
import ru.coursework.library.databinding.ActivityMainBinding;
import ru.coursework.library.databinding.BookRowBinding;

public class MainActivity extends Activity {
    private static final String QUERY = "query";
    private Library library;
    private String submittedQuery;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        library = new Library(this);

        binding.search.setOnClickListener(v -> search());
        binding.query.setOnEditorActionListener((v, action, event) -> {
            if (action != EditorInfo.IME_ACTION_SEARCH) return false;
            search();
            return true;
        });
        load(state == null ? null : state.getString(QUERY));
    }

    private void search() {
        String query = binding.query.getText().toString().trim();
        if (query.isEmpty()) {
            binding.query.requestFocus();
            binding.query.setError(getString(R.string.required));
            return;
        }
        getSystemService(InputMethodManager.class).hideSoftInputFromWindow(binding.query.getWindowToken(), 0);
        load(query);
    }

    private void load(String query) {
        submittedQuery = query;
        binding.status.setVisibility(View.GONE);
        binding.empty.setVisibility(View.GONE);
        binding.loading.getRoot().setVisibility(View.VISIBLE);
        binding.books.setVisibility(View.GONE);
        library.search(query, this::show);
    }

    private void show(List<Book> books, Library.Error error) {
        binding.loading.getRoot().setVisibility(View.GONE);
        boolean empty = books == null || books.isEmpty();
        if (error != null) {
            binding.status.setVisibility(View.VISIBLE);
            binding.status.setText(BookText.error(this, error, !empty));
        } else if (empty) {
            binding.empty.setVisibility(View.VISIBLE);
        }
        if (empty) return;

        binding.books.setAdapter(new ArrayAdapter<Book>(this, R.layout.book_row, books) {
            @Override
            public View getView(int position, View row, ViewGroup parent) {
                BookRowBinding item = row == null
                        ? BookRowBinding.inflate(getLayoutInflater(), parent, false)
                        : BookRowBinding.bind(row);
                BookView.bind(item.cover, item.title, item.authors, getItem(position));
                return item.getRoot();
            }
        });
        binding.books.setOnItemClickListener((parent, view, position, id) ->
                startActivity(new Intent(this, DetailActivity.class)
                        .putExtra(DetailActivity.ID, books.get(position).id)));
        binding.books.setVisibility(View.VISIBLE);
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
