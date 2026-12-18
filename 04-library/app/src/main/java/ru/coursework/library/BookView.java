package ru.coursework.library;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import ru.coursework.library.data.Book;

final class BookView {
    private static final int[] COVERS = {
            R.drawable.cover_mountain, R.drawable.cover_leaf, R.drawable.cover_ocean,
            R.drawable.cover_orbit, R.drawable.cover_arch, R.drawable.cover_sun
    };

    private BookView() {}

    static void bind(View view, Book book) {
        ImageView cover = view.findViewById(R.id.cover);
        TextView title = view.findViewById(R.id.title);
        TextView authors = view.findViewById(R.id.authors);

        cover.setImageResource(COVERS[book.id % COVERS.length]);
        title.setText(book.title);
        authors.setText(BookText.authors(view.getContext(), book));
    }
}
