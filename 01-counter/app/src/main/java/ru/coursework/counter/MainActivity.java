package ru.coursework.counter;

import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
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
        String number = String.valueOf(counter.value());
        Counter.Status status = counter.status();
        countView.setText(number);
        // Keep longer numbers inside the circle without changing the displayed value.
        countView.setTextSize(TypedValue.COMPLEX_UNIT_PX,
                getResources().getDimension(R.dimen.disc) * 0.9f / Math.max(2.5f, number.length()));
        countView.setBackgroundResource(switch (status) {
            case ZERO -> R.drawable.disc_zero;
            case SMALL -> R.drawable.disc_small;
            case LARGE -> R.drawable.disc_large;
        });
        int statusColor = getColor(status == Counter.Status.ZERO ? R.color.zero_text : R.color.accent);
        statusView.setTextColor(statusColor);
        countView.setTextColor(status == Counter.Status.LARGE ? getColor(android.R.color.white) : statusColor);

        statusView.setText(switch (status) {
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
