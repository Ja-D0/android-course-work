package ru.coursework.businesscard;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        findViewById(R.id.greetingButton).setOnClickListener(view ->
            Toast.makeText(this, R.string.greeting, Toast.LENGTH_SHORT).show());
    }
}
