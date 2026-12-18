package ru.coursework.students;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends ComponentActivity {
    private static final String KEY_SELECTION = "selection";
    private String selectedName;
    private TextView selection;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        selection = findViewById(R.id.selection);
        if (state != null) {
            showSelection(state.getString(KEY_SELECTION));
        }

        ActivityResultLauncher<Intent> details = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(), result -> {
                    Intent data = result.getData();
                    if (result.getResultCode() == RESULT_OK && data != null) {
                        showSelection(data.getStringExtra(DetailActivity.EXTRA_NAME));
                    }
                });

        RecyclerView list = findViewById(R.id.students);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(new StudentAdapter(Student.samples(),
                student -> details.launch(DetailActivity.intent(this, student))));
    }

    private void showSelection(String name) {
        if (name != null && !name.trim().isEmpty()) {
            selectedName = name;
            selection.setText(getString(R.string.selected, name));
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putString(KEY_SELECTION, selectedName);
        super.onSaveInstanceState(state);
    }
}
