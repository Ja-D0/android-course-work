package ru.coursework.counter;

import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.TextView;

import ru.coursework.counter.databinding.ActivityMainBinding;

public class MainActivity extends Activity {
    private static final String KEY_COUNT = "count";

    private Counter counter;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        counter = new Counter(state == null ? 0 : state.getInt(KEY_COUNT));

        binding.actions.increment.setOnClickListener(view -> {
            counter.increment();
            render();
        });
        binding.actions.decrement.setOnClickListener(view -> {
            counter.decrement();
            render();
        });
        render();
    }

    private void render() {
        String number = String.valueOf(counter.value());
        Counter.Status status = counter.status();
        TextView countView = binding.display.count;
        TextView statusView = binding.display.status;
        countView.setText(number);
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
