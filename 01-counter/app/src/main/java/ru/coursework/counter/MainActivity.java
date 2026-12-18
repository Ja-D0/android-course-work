package ru.coursework.counter;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String KEY_COUNT = "count";

    private Counter counter;
    private TextView countView;
    private TextView statusView;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_main);
        counter = new Counter(state == null ? 0 : state.getInt(KEY_COUNT));
        countView = findViewById(R.id.count);
        statusView = findViewById(R.id.status);

        findViewById(R.id.increment).setOnClickListener(view -> {
            counter.increment();
            render();
        });
        findViewById(R.id.decrement).setOnClickListener(view -> {
            counter.decrement();
            render();
        });
        render();
    }

    private void render() {
        countView.setText(String.valueOf(counter.value()));
        statusView.setText(switch (counter.status()) {
            case ZERO -> R.string.zero;
            case SMALL -> R.string.small;
            case LARGE -> R.string.large;
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        state.putInt(KEY_COUNT, counter.value());
        super.onSaveInstanceState(state);
    }
}
