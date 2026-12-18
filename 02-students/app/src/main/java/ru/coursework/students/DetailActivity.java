package ru.coursework.students;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import java.util.Locale;

public class DetailActivity extends Activity {
    static final String EXTRA_NAME = "name";
    private static final String EXTRA_GROUP = "group";
    private static final String EXTRA_EMAIL = "email";
    private static final String EXTRA_GRADE = "grade";

    static Intent intent(Context context, Student student) {
        return new Intent(context, DetailActivity.class)
                .putExtra(EXTRA_NAME, student.name)
                .putExtra(EXTRA_GROUP, student.group)
                .putExtra(EXTRA_EMAIL, student.email)
                .putExtra(EXTRA_GRADE, student.grade);
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        Intent data = getIntent();
        String name = data.getStringExtra(EXTRA_NAME);
        String group = data.getStringExtra(EXTRA_GROUP);
        String email = data.getStringExtra(EXTRA_EMAIL);
        if (name == null || group == null || email == null || !data.hasExtra(EXTRA_GRADE)) {
            finish();
            return;
        }

        setContentView(R.layout.activity_detail);
        TextView title = findViewById(R.id.name);
        TextView avatar = findViewById(R.id.initials);
        TextView groupView = findViewById(R.id.group);
        TextView emailView = findViewById(R.id.email);
        TextView gradeView = findViewById(R.id.grade);
        avatar.setText(StudentAdapter.initials(name));
        title.setText(name);
        groupView.setText(group);
        emailView.setText(email);
        double grade = data.getDoubleExtra(EXTRA_GRADE, 0);
        gradeView.setText(String.format(Locale.forLanguageTag("ru-RU"), getString(R.string.grade_value), grade));
        findViewById(R.id.select).setOnClickListener(view -> {
            setResult(RESULT_OK, new Intent().putExtra(EXTRA_NAME, name));
            finish();
        });
    }
}
