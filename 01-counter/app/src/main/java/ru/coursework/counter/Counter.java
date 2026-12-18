package ru.coursework.counter;

final class Counter {
    enum Status { ZERO, SMALL, LARGE }

    private static final int LARGE_FROM = 10;
    private int value;

    Counter(int initialValue) {
        value = Math.max(0, initialValue);
    }

    int value() {
        return value;
    }

    void increment() {
        if (value < Integer.MAX_VALUE) {
            value++;
        }
    }

    void decrement() {
        if (value > 0) {
            value--;
        }
    }

    Status status() {
        if (value == 0) {
            return Status.ZERO;
        }
        return value < LARGE_FROM ? Status.SMALL : Status.LARGE;
    }
}
