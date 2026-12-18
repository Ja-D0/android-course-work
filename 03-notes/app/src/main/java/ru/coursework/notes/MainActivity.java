package ru.coursework.notes;

import android.app.AlertDialog;
import android.os.Bundle;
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

public class MainActivity extends ComponentActivity {
    private final DateFormat dateFormat = DateFormat.getDateTimeInstance();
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
        if (state != null && state.containsKey("editedId")) {
            openEditor(state.getLong("editedId"), state.getString("title"), state.getString("body"));
        }
    }

    private void render(List<Note> notes) {
        if (notes == null) return;
        List<Note> ordered = new ArrayList<>(notes);
        if (!newestFirst.isChecked()) Collections.reverse(ordered);
        List<String> rows = new ArrayList<>();
        for (Note note : ordered) {
            String date = getString(R.string.created, dateFormat.format(new Date(note.createdAt)));
            rows.add(note.title + "\n" + date + (note.body.isEmpty() ? "" : "\n" + note.body));
        }
        list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows));
        list.setOnItemClickListener((parent, view, position, id) -> {
            Note note = ordered.get(position);
            openEditor(note.id, note.title, note.body);
        });
    }

    private void openEditor(long id, String title, String body) {
        editedId = id;
        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle(id == 0 ? R.string.add : R.string.edit)
                .setView(R.layout.editor)
                .setPositiveButton(R.string.save, null)
                .setNegativeButton(android.R.string.cancel, null);
        if (id != 0) builder.setNeutralButton(R.string.delete, null);
        editor = builder.show();
        EditText titleField = editor.findViewById(R.id.title);
        EditText bodyField = editor.findViewById(R.id.body);
        titleField.setText(title);
        bodyField.setText(body);
        editor.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String heading = titleField.getText().toString().trim();
            if (heading.isEmpty()) {
                titleField.setError(getString(R.string.required));
                return;
            }
            editorState.pendingWrite = store.save(id, heading, bodyField.getText().toString());
            awaitWrite();
        });
        if (id != 0) {
            editor.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(v -> {
                editorState.pendingWrite = store.delete(id);
                awaitWrite();
            });
        }
        if (editorState.pendingWrite != null) awaitWrite();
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
            state.putLong("editedId", editedId);
            state.putString("title", title.getText().toString());
            state.putString("body", body.getText().toString());
        }
    }

    @Override
    protected void onDestroy() {
        if (editor != null) editor.dismiss();
        store.close();
        super.onDestroy();
    }
}
