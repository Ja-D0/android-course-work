package ru.coursework.personal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import ru.coursework.personal.data.Book;

final class BookAdapter extends ListAdapter<Book, BookAdapter.Row> {
    BookAdapter() {
        super(new DiffUtil.ItemCallback<Book>() {
            @Override
            public boolean areItemsTheSame(@NonNull Book oldBook, @NonNull Book newBook) {
                return oldBook.id == newBook.id;
            }

            @Override
            public boolean areContentsTheSame(@NonNull Book oldBook, @NonNull Book newBook) {
                return oldBook.title.equals(newBook.title) && oldBook.authors.equals(newBook.authors)
                        && oldBook.downloads == newBook.downloads;
            }
        });
        setStateRestorationPolicy(StateRestorationPolicy.PREVENT_WHEN_EMPTY);
    }

    @NonNull
    @Override
    public Row onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.book_row, parent, false);
        return new Row(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Row row, int position) {
        Book book = getItem(position);
        row.title.setText(book.title);
        row.authors.setText(book.authors.isEmpty()
                ? row.itemView.getContext().getString(R.string.unknown_author) : book.authors);
        row.itemView.setOnClickListener(view -> DetailActivity.open(view.getContext(), book));
    }

    static final class Row extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView authors;

        Row(View view) {
            super(view);
            title = view.findViewById(R.id.title);
            authors = view.findViewById(R.id.authors);
        }
    }
}
