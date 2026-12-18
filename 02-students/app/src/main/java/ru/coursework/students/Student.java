package ru.coursework.students;

import java.util.Arrays;
import java.util.List;

final class Student {
    final String name;
    final String group;
    final String email;
    final double grade;

    private Student(String name, String group, String email, double grade) {
        this.name = name;
        this.group = group;
        this.email = email;
        this.grade = grade;
    }

    static List<Student> samples() {
        return Arrays.asList(
                new Student("Анна Соколова", "ПИ-101", "anna@example.org", 4.7),
                new Student("Михаил Белов", "ПИ-101", "mikhail@example.org", 3.9),
                new Student("Инна Романова", "ПИ-102", "inna@example.org", 4.3),
                new Student("Иван Громов", "ПИ-102", "ivan@example.org", 4.2),
                new Student("Ольга Орлова", "ПИ-103", "olga@example.org", 4.9),
                new Student("Егор Волков", "ПИ-103", "egor@example.org", 4.0),
                new Student("Яна Ветрова", "ПИ-104", "yana@example.org", 3.8),
                new Student("Лев Морозов", "ПИ-104", "lev@example.org", 4.8),
                new Student("Алла Петрова", "ПИ-105", "alla@example.org", 4.5),
                new Student("Юрий Макаров", "ПИ-105", "yuri@example.org", 4.6)
        );
    }
}
