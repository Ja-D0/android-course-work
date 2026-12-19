package ru.coursework.personal;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import ru.coursework.personal.data.Book;
import ru.coursework.personal.databinding.BookRowBinding;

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
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new Row(BookRowBinding.inflate(inflater, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Row row, int position) {
        Book book = getItem(position);
        row.binding.title.setText(book.title);
        row.binding.authors.setText(book.authors.isEmpty()
                ? row.itemView.getContext().getString(R.string.unknown_author) : book.authors);
        row.itemView.setOnClickListener(view -> DetailActivity.open(view.getContext(), book));
    }

    static final class Row extends RecyclerView.ViewHolder {
        final BookRowBinding binding;

        Row(BookRowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
