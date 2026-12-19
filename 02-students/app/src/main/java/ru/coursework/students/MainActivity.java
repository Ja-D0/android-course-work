package ru.coursework.students;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.coursework.students.databinding.ActivityMainBinding;

public class MainActivity extends ComponentActivity {
    private static final String KEY_SELECTION = "selection";
    private String selectedName;
    private StudentAdapter adapter;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ActivityResultLauncher<Intent> details = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(), result -> {
                    Intent data = result.getData();
                    if (result.getResultCode() == RESULT_OK && data != null) {
                        showSelection(data.getStringExtra(DetailActivity.EXTRA_NAME));
                    }
                });

        RecyclerView list = binding.students;
        list.setLayoutManager(new LinearLayoutManager(this));
        adapter = new StudentAdapter(Student.samples(),
                student -> details.launch(DetailActivity.intent(this, student)));
        list.setAdapter(adapter);
        if (state != null) {
            showSelection(state.getString(KEY_SELECTION));
        }
    }

    private void showSelection(String name) {
        if (name != null && !name.trim().isEmpty()) {
            selectedName = name;
            adapter.highlightSelection(name);
            binding.selection.setBackgroundResource(R.drawable.badge);
            binding.selection.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_check, 0, 0, 0);
            binding.selection.setTextColor(getColor(R.color.blue));
            binding.selection.setTextSize(17);
            binding.selection.setText(getString(R.string.selected, name));
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putString(KEY_SELECTION, selectedName);
        super.onSaveInstanceState(state);
    }
}
