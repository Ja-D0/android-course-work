package ru.coursework.notes;

import android.app.AlertDialog;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import ru.coursework.notes.databinding.ActivityMainBinding;
import ru.coursework.notes.databinding.EditorBinding;

public class MainActivity extends ComponentActivity {
    private static final String KEY_EDITED_ID = "editedId";
    private static final String KEY_TITLE = "title";
    private static final String KEY_BODY = "body";

    private final DateFormat dateFormat = DateFormat.getDateTimeInstance(
            DateFormat.DEFAULT, DateFormat.DEFAULT, Locale.forLanguageTag("ru-RU"));
    private NoteStore store;
    private EditorBinding editorBinding;
    private AlertDialog editor;
    private long editedId;
    private EditorState editorState;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        store = new NoteStore(this);
        editorState = new ViewModelProvider(this).get(EditorState.class);

        binding.notes.setEmptyView(binding.empty);

        binding.newestFirst.setChecked(store.newestFirst());
        binding.newestFirst.setOnCheckedChangeListener((button, checked) -> {
            store.setNewestFirst(checked);
            render(store.notes.getValue());
        });

        store.notes.observe(this, this::render);
        binding.add.setOnClickListener(v -> openEditor(0, "", ""));

        if (state != null && state.containsKey(KEY_EDITED_ID)) {
            openEditor(state.getLong(KEY_EDITED_ID), state.getString(KEY_TITLE), state.getString(KEY_BODY));
        }
    }

    private void render(List<Note> notes) {
        if (notes == null) {
            return;
        }

        List<Note> ordered = new ArrayList<>(notes);
        if (!binding.newestFirst.isChecked()) {
            Collections.reverse(ordered);
        }

        List<CharSequence> rows = new ArrayList<>();
        for (Note note : ordered) {
            rows.add(formatNote(note));
        }

        binding.notes.setAdapter(new ArrayAdapter<>(this, R.layout.note_row, rows));
        binding.notes.setOnItemClickListener((parent, view, position, id) -> {
            Note note = ordered.get(position);
            openEditor(note.id, note.title, note.body);
        });
    }

    private CharSequence formatNote(Note note) {
        String date = getString(R.string.created, dateFormat.format(new Date(note.createdAt)));
        String body = note.body.isEmpty() ? "" : "\n" + note.body;
        SpannableString row = new SpannableString(note.title + "\n" + date + body);
        int titleEnd = note.title.length();
        int dateStart = titleEnd + 1;
        int dateEnd = dateStart + date.length();
        int flags = Spanned.SPAN_EXCLUSIVE_EXCLUSIVE;
        row.setSpan(new StyleSpan(Typeface.BOLD), 0, titleEnd, flags);
        row.setSpan(new RelativeSizeSpan(1.25f), 0, titleEnd, flags);
        row.setSpan(new RelativeSizeSpan(0.85f), dateStart, dateEnd, flags);
        row.setSpan(new ForegroundColorSpan(getColor(R.color.date)), dateStart, dateEnd, flags);
        return row;
    }

    private void openEditor(long id, String title, String body) {
        editedId = id;
        boolean isNewNote = id == 0;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        editorBinding = EditorBinding.inflate(LayoutInflater.from(builder.getContext()));
        builder.setTitle(isNewNote ? R.string.add : R.string.edit)
                .setView(editorBinding.getRoot())
                .setPositiveButton(R.string.save, null)
                .setNegativeButton(R.string.cancel, null);
        if (!isNewNote) {
            builder.setNeutralButton(R.string.delete, null);
        }
        editor = builder.show();

        editorBinding.title.setText(title);
        editorBinding.body.setText(body);

        editor.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(v -> saveNote(id));
        if (!isNewNote) {
            editor.getButton(AlertDialog.BUTTON_NEUTRAL).setTextColor(getColor(R.color.delete));
            editor.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(v -> {
                editorState.pendingWrite = store.delete(id);
                awaitWrite();
            });
        }

        if (editorState.pendingWrite != null) {
            awaitWrite();
        }
    }

    private void saveNote(long id) {
        String title = editorBinding.title.getText().toString().trim();
        if (title.isEmpty()) {
            editorBinding.title.setError(getString(R.string.required));
            return;
        }

        editorState.pendingWrite = store.save(id, title, editorBinding.body.getText().toString());
        awaitWrite();
    }

    private void awaitWrite() {
        setEditorEnabled(false);
        editorState.pendingWrite.observe(this, success -> {
            editorState.pendingWrite.removeObservers(this);
            editorState.pendingWrite = null;
            if (success) {
                editor.dismiss();
            } else {
                setEditorEnabled(true);
                Toast.makeText(this, R.string.write_failed, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void setEditorEnabled(boolean enabled) {
        editor.setCancelable(enabled);
        editorBinding.title.setEnabled(enabled);
        editorBinding.body.setEnabled(enabled);
        editor.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(enabled);
        editor.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(enabled);
        if (editedId != 0) editor.getButton(AlertDialog.BUTTON_NEUTRAL).setEnabled(enabled);
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        if (editor != null && editor.isShowing()) {
            state.putLong(KEY_EDITED_ID, editedId);
            state.putString(KEY_TITLE, editorBinding.title.getText().toString());
            state.putString(KEY_BODY, editorBinding.body.getText().toString());
        }
    }

    @Override
    protected void onDestroy() {
        if (editor != null) editor.dismiss();
        store.close();
        super.onDestroy();
    }
}
