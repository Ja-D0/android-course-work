package ru.coursework.personal;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ru.coursework.personal.data.Book;
import ru.coursework.personal.data.Catalog;

public class MainActivity extends ComponentActivity {
    private static final String DRAFT = "nameDraft";
    private final BookAdapter adapter = new BookAdapter();
    private CatalogViewModel model;
    private List<Book> favorites;
    private TextView message;
    private Button retry;
    private Button reader;
    private AlertDialog nameDialog;
    private EditText nameInput;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        model = new ViewModelProvider(this).get(CatalogViewModel.class);

        reader = findViewById(R.id.reader);
        showName();
        reader.setOnClickListener(view -> editName(model.library.readerName()));
        if (state != null && state.containsKey(DRAFT)) editName(state.getString(DRAFT));

        message = findViewById(R.id.message);
        retry = findViewById(R.id.retry);
        retry.setOnClickListener(view -> model.reload());
        setupList();
        model.catalog.observe(this, catalog -> render());
        model.library.favorites().observe(this, books -> {
            favorites = books;
            if (model.showingFavorites) render();
        });
    }

    private void setupList() {
        RecyclerView list = findViewById(R.id.books);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);

        RadioGroup tabs = findViewById(R.id.tabs);
        tabs.check(model.showingFavorites ? R.id.favorites : R.id.catalog);
        tabs.setOnCheckedChangeListener((group, id) -> {
            model.showingFavorites = id == R.id.favorites;
            list.scrollToPosition(0);
            render();
        });
    }

    private void render() {
        Catalog catalog = model.catalog.getValue();
        if (model.showingFavorites) {
            showBooks(favorites, R.string.no_favorites);
        } else if (catalog == null) {
            showBooks(null, R.string.no_books);
        } else if (catalog.error == null) {
            showBooks(catalog.books, R.string.no_books);
        } else {
            adapter.submitList(catalog.books);
            String error = getString(errorMessage(catalog.error));
            boolean cached = !catalog.books.isEmpty() && catalog.error != Catalog.Error.STORAGE;
            message.setText(cached ? getString(R.string.cached, error) : error);
            message.setVisibility(View.VISIBLE);
            retry.setVisibility(View.VISIBLE);
        }
    }

    private void showBooks(List<Book> books, int emptyMessage) {
        adapter.submitList(books);
        retry.setVisibility(View.GONE);
        message.setText(books == null ? R.string.loading : emptyMessage);
        message.setVisibility(books == null || books.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private int errorMessage(Catalog.Error error) {
        return switch (error) {
            case NETWORK -> R.string.network_error;
            case SERVER -> R.string.server_error;
            case FORMAT -> R.string.format_error;
            case STORAGE -> R.string.storage_error;
        };
    }

    private void showName() {
        String name = model.library.readerName();
        reader.setText(name.isEmpty() ? getString(R.string.enter_name) : getString(R.string.hello, name));
    }

    private void editName(String draft) {
        nameDialog = new AlertDialog.Builder(this)
                .setTitle(R.string.reader_name)
                .setView(R.layout.reader_name)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.save, (window, which) -> {
                    model.library.saveName(nameInput.getText().toString().trim());
                    showName();
                }).show();
        nameInput = nameDialog.findViewById(R.id.name_input);
        nameInput.setText(draft);
        nameInput.setSelection(draft.length());
    }

    @Override
    protected void onDestroy() {
        if (nameDialog != null) nameDialog.dismiss();
        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        if (nameDialog != null && nameDialog.isShowing()) {
            state.putString(DRAFT, nameInput.getText().toString());
        }
    }
}
