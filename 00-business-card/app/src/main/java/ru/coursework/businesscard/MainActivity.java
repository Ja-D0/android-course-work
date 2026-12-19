package ru.coursework.businesscard;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

import ru.coursework.businesscard.databinding.ActivityMainBinding;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.interests.greetingButton.setOnClickListener(view ->
            Toast.makeText(this, R.string.greeting, Toast.LENGTH_SHORT).show());
    }
}
