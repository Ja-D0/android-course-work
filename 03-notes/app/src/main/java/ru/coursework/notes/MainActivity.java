package ru.coursework.notes;

import android.app.AlertDialog;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends ComponentActivity {
    private static final String KEY_EDITED_ID = "editedId";
    private static final String KEY_TITLE = "title";
    private static final String KEY_BODY = "body";

    private final DateFormat dateFormat = DateFormat.getDateTimeInstance(
            DateFormat.DEFAULT, DateFormat.DEFAULT, Locale.forLanguageTag("ru-RU"));
    private NoteStore store;
    private ListView list;
    private CheckBox newestFirst;
    private AlertDialog editor;
    private long editedId;
    private EditorState editorState;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);

        store = new NoteStore(this);
        editorState = new ViewModelProvider(this).get(EditorState.class);

        list = findViewById(R.id.notes);
        list.setEmptyView(findViewById(R.id.empty));

        newestFirst = findViewById(R.id.newestFirst);
        newestFirst.setChecked(store.newestFirst());
        newestFirst.setOnCheckedChangeListener((button, checked) -> {
            store.setNewestFirst(checked);
            render(store.notes.getValue());
        });

        store.notes.observe(this, this::render);
        findViewById(R.id.add).setOnClickListener(v -> openEditor(0, "", ""));

        if (state != null && state.containsKey(KEY_EDITED_ID)) {
            openEditor(state.getLong(KEY_EDITED_ID), state.getString(KEY_TITLE), state.getString(KEY_BODY));
        }
    }

    private void render(List<Note> notes) {
        if (notes == null) {
            return;
        }

        List<Note> ordered = new ArrayList<>(notes);
        if (!newestFirst.isChecked()) {
            Collections.reverse(ordered);
        }

        List<CharSequence> rows = new ArrayList<>();
        for (Note note : ordered) {
            rows.add(formatNote(note));
        }

        list.setAdapter(new ArrayAdapter<>(this, R.layout.note_row, rows));
        list.setOnItemClickListener((parent, view, position, id) -> {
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
        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle(isNewNote ? R.string.add : R.string.edit)
                .setView(R.layout.editor)
                .setPositiveButton(R.string.save, null)
                .setNegativeButton(R.string.cancel, null);
        if (!isNewNote) {
            builder.setNeutralButton(R.string.delete, null);
        }
        editor = builder.show();

        EditText titleField = editor.findViewById(R.id.title);
        EditText bodyField = editor.findViewById(R.id.body);
        titleField.setText(title);
        bodyField.setText(body);

        editor.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(v -> saveNote(id, titleField, bodyField));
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

    private void saveNote(long id, EditText titleField, EditText bodyField) {
        String title = titleField.getText().toString().trim();
        if (title.isEmpty()) {
            titleField.setError(getString(R.string.required));
            return;
        }

        editorState.pendingWrite = store.save(id, title, bodyField.getText().toString());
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
        editor.findViewById(R.id.title).setEnabled(enabled);
        editor.findViewById(R.id.body).setEnabled(enabled);
        editor.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(enabled);
        editor.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(enabled);
        if (editedId != 0) editor.getButton(AlertDialog.BUTTON_NEUTRAL).setEnabled(enabled);
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        if (editor != null && editor.isShowing()) {
            EditText title = editor.findViewById(R.id.title);
            EditText body = editor.findViewById(R.id.body);
            state.putLong(KEY_EDITED_ID, editedId);
            state.putString(KEY_TITLE, title.getText().toString());
            state.putString(KEY_BODY, body.getText().toString());
        }
    }

    @Override
    protected void onDestroy() {
        if (editor != null) editor.dismiss();
        store.close();
        super.onDestroy();
    }
}
